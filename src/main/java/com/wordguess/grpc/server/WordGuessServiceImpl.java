package com.wordguess.grpc.server;

import com.wordguess.grpc.*;
import io.grpc.stub.StreamObserver;
import java.util.*;
import java.util.concurrent.*;

public class WordGuessServiceImpl extends WordGuessServiceGrpc.WordGuessServiceImplBase {

    // Game State
    private final List<String> words = new ArrayList<>();
    private final List<String> hints = new ArrayList<>();
    private final String[][] matrix = new String[10][10];
    private final Map<String, PlayerSession> players = new ConcurrentHashMap<>();
    private final Map<String, StreamObserver<GameUpdate>> observers = new ConcurrentHashMap<>();

    private int currentRound = 0;
    private final Map<String, String> currentGuesses = new ConcurrentHashMap<>();
    private ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    private boolean gameStarted = false;

    // Inner class for Player Session
    private static class PlayerSession {
        String sessionId;
        String playerName;
        int score;

        PlayerSession(String sessionId, String playerName) {
            this.sessionId = sessionId;
            this.playerName = playerName;
            this.score = 0;
        }
    }

    public WordGuessServiceImpl() {
        loadWords();
        loadHints();
        initializeMatrix();
    }

    private void loadWords() {
        try (Scanner scanner = new Scanner(getClass().getResourceAsStream("/words.txt"))) {
            while (scanner.hasNextLine()) {
                words.add(scanner.nextLine().trim());
            }
        } catch (Exception e) {
            System.err.println("Error loading words: " + e.getMessage());
        }
    }

    private void loadHints() {
        try (Scanner scanner = new Scanner(getClass().getResourceAsStream("/indications.txt"))) {
            while (scanner.hasNextLine()) {
                hints.add(scanner.nextLine().trim());
            }
        } catch (Exception e) {
            System.err.println("Error loading hints: " + e.getMessage());
        }
    }

    private void initializeMatrix() {
        for (int i = 0; i < 10; i++) {
            String word = words.get(i);
            for (int j = 0; j < 10; j++) {
                if (j < word.length()) {
                    matrix[i][j] = "*"; // Masked initially
                } else {
                    matrix[i][j] = " "; // Empty space
                }
            }
        }
    }

    @Override
    public void registerPlayer(RegisterRequest request, StreamObserver<RegisterResponse> responseObserver) {
        String sessionId = UUID.randomUUID().toString();
        PlayerSession session = new PlayerSession(sessionId, request.getPlayerName());
        players.put(sessionId, session);

        System.out.println("Player registered: " + request.getPlayerName() + " (" + sessionId + ")");

        RegisterResponse response = RegisterResponse.newBuilder()
                .setSessionId(sessionId)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();

        if (!gameStarted && players.size() >= 1) { // Start game when first player joins (for testing)
            startGame();
        }
    }

    private void startGame() {
        if (gameStarted)
            return;
        gameStarted = true;
        System.out.println("Starting game...");
        startNewRound();
    }

    private void startNewRound() {
        if (currentRound >= 10) {
            endGame();
            return;
        }

        currentRound++;
        currentGuesses.clear();

        // Broadcast new round
        GameUpdate update = GameUpdate.newBuilder()
                .setType(UpdateType.NEW_ROUND)
                .setRoundNumber(currentRound)
                .setMessage(hints.get(currentRound - 1))
                .build();
        broadcastUpdate(update);

        // Schedule end of round
        scheduler.schedule(this::endRound, 60, TimeUnit.SECONDS);
    }

    private void endRound() {
        // Reveal word in matrix
        String word = words.get(currentRound - 1);
        for (int j = 0; j < word.length(); j++) {
            matrix[currentRound - 1][j] = String.valueOf(word.charAt(j));
        }

        // Calculate scores (logic in submitGuess, here we just notify)
        GameUpdate update = GameUpdate.newBuilder()
                .setType(UpdateType.ROUND_RESULT)
                .setRoundNumber(currentRound)
                .setMessage("Round ended. Word was: " + word)
                .build();
        broadcastUpdate(update);

        // Start next round after a short delay
        scheduler.schedule(this::startNewRound, 5, TimeUnit.SECONDS);
    }

    private void endGame() {
        GameUpdate update = GameUpdate.newBuilder()
                .setType(UpdateType.GAME_END)
                .setMessage("Game Over!")
                .build();
        broadcastUpdate(update);
        scheduler.shutdown();
    }

    private void broadcastUpdate(GameUpdate update) {
        for (StreamObserver<GameUpdate> observer : observers.values()) {
            try {
                observer.onNext(update);
            } catch (Exception e) {
                // Handle disconnected clients
            }
        }
    }

    @Override
    public void getMatrix(MatrixRequest request, StreamObserver<MatrixResponse> responseObserver) {
        List<String> rows = new ArrayList<>();
        for (String[] row : matrix) {
            StringBuilder sb = new StringBuilder();
            for (String cell : row) {
                sb.append(cell).append(" ");
            }
            rows.add(sb.toString().trim());
        }

        MatrixResponse response = MatrixResponse.newBuilder()
                .addAllRows(rows)
                .setCurrentRound(currentRound)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void streamGameUpdates(StreamRequest request, StreamObserver<GameUpdate> responseObserver) {
        String sessionId = request.getSessionId();
        observers.put(sessionId, responseObserver);
        System.out.println("Client connected for updates: " + sessionId);

        // Send initial update if game is in progress
        if (gameStarted) {
            GameUpdate update = GameUpdate.newBuilder()
                    .setType(UpdateType.NEW_ROUND)
                    .setRoundNumber(currentRound)
                    .setMessage(currentRound > 0 ? hints.get(currentRound - 1) : "Waiting for round 1...")
                    .build();
            responseObserver.onNext(update);
        }
    }

    @Override
    public void submitGuess(GuessRequest request, StreamObserver<GuessResponse> responseObserver) {
        String sessionId = request.getSessionId();
        String guess = request.getGuess().toUpperCase();

        if (currentRound == 0 || currentRound > 10) {
            responseObserver.onNext(GuessResponse.newBuilder().setCorrect(false).setMessage("Game not active").build());
            responseObserver.onCompleted();
            return;
        }

        String targetWord = words.get(currentRound - 1);
        boolean correct = false;
        int points = 0;
        String message = "";

        if (guess.equals(targetWord)) {
            if (!currentGuesses.containsKey(sessionId)) {
                correct = true;
                points = 10;
                message = "Correct! +10 points";

                PlayerSession player = players.get(sessionId);
                if (player != null) {
                    player.score += points;
                }
                currentGuesses.put(sessionId, guess);

                // Reveal word immediately if guessed? TP says "Si correct : ajouter 10 points
                // et enregistrer la proposition".
                // TP also says "Si au moins un joueur a trouvé : le mot est révélé avec le
                // suffixe (C)".
                // We should probably update the matrix here or at end of round.
                // "Si un joueur trouve le mot : +10 points".
                // "A la fin de la manche : Si au moins un joueur a trouvé : le mot est révélé
                // avec le suffixe (C)".
                // So we don't reveal immediately in the matrix, but we record it.
            } else {
                message = "You already guessed correctly this round.";
            }
        } else {
            message = "Incorrect.";
            if (!currentGuesses.containsKey(sessionId)) {
                currentGuesses.put(sessionId, guess); // Only one attempt per round?
                // TP says "Chaque joueur a une seule tentative par manche".
            } else {
                message = "You have already used your attempt for this round.";
            }
        }

        GuessResponse response = GuessResponse.newBuilder()
                .setCorrect(correct)
                .setPointsAwarded(points)
                .setMessage(message)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getScores(ScoreRequest request, StreamObserver<ScoreResponse> responseObserver) {
        List<PlayerScore> scoreList = new ArrayList<>();
        players.values().stream()
                .sorted((p1, p2) -> Integer.compare(p2.score, p1.score))
                .forEach(p -> scoreList.add(PlayerScore.newBuilder()
                        .setPlayerName(p.playerName)
                        .setScore(p.score)
                        .build()));

        ScoreResponse response = ScoreResponse.newBuilder()
                .addAllScores(scoreList)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
