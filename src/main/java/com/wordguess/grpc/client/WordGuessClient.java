package com.wordguess.grpc.client;

import com.wordguess.grpc.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

import java.util.Scanner;
import java.util.concurrent.CountDownLatch;

public class WordGuessClient {

    private final WordGuessServiceGrpc.WordGuessServiceBlockingStub blockingStub;
    private final WordGuessServiceGrpc.WordGuessServiceStub asyncStub;
    private String sessionId;
    private String playerName;

    public WordGuessClient(ManagedChannel channel) {
        blockingStub = WordGuessServiceGrpc.newBlockingStub(channel);
        asyncStub = WordGuessServiceGrpc.newStub(channel);
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        playerName = scanner.nextLine();

        register();

        // Start listening for updates in a separate thread
        new Thread(this::listenForUpdates).start();

        // Main loop for user input
        while (true) {
            System.out.println("\nOptions: [1] View Matrix [2] Submit Guess [3] View Scores [4] Quit");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewMatrix();
                    break;
                case "2":
                    System.out.print("Enter your guess: ");
                    String guess = scanner.nextLine();
                    submitGuess(guess);
                    break;
                case "3":
                    viewScores();
                    break;
                case "4":
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void register() {
        RegisterRequest request = RegisterRequest.newBuilder().setPlayerName(playerName).build();
        RegisterResponse response = blockingStub.registerPlayer(request);
        sessionId = response.getSessionId();
        System.out.println("Registered successfully! Session ID: " + sessionId);
    }

    private void listenForUpdates() {
        StreamRequest request = StreamRequest.newBuilder().setSessionId(sessionId).build();
        CountDownLatch latch = new CountDownLatch(1);

        asyncStub.streamGameUpdates(request, new StreamObserver<GameUpdate>() {
            @Override
            public void onNext(GameUpdate update) {
                if (update.getType() == UpdateType.NEW_ROUND) {
                    System.out.println("\n--- NEW ROUND " + update.getRoundNumber() + " ---");
                    System.out.println("Hint: " + update.getMessage());
                } else if (update.getType() == UpdateType.ROUND_RESULT) {
                    System.out.println("\n--- ROUND ENDED ---");
                    System.out.println(update.getMessage());
                } else if (update.getType() == UpdateType.GAME_END) {
                    System.out.println("\n--- GAME OVER ---");
                    System.out.println(update.getMessage());
                    System.exit(0);
                }
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Error receiving updates: " + t.getMessage());
                latch.countDown();
            }

            @Override
            public void onCompleted() {
                System.out.println("Server closed connection.");
                latch.countDown();
            }
        });

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void viewMatrix() {
        MatrixRequest request = MatrixRequest.newBuilder().setSessionId(sessionId).build();
        MatrixResponse response = blockingStub.getMatrix(request);

        System.out.println("\n--- Game Matrix (Round " + response.getCurrentRound() + ") ---");
        for (String row : response.getRowsList()) {
            System.out.println(row);
        }
    }

    private void submitGuess(String guess) {
        GuessRequest request = GuessRequest.newBuilder()
                .setSessionId(sessionId)
                .setGuess(guess)
                .build();
        GuessResponse response = blockingStub.submitGuess(request);

        System.out.println(response.getMessage());
        if (response.getCorrect()) {
            System.out.println("You earned " + response.getPointsAwarded() + " points!");
        }
    }

    private void viewScores() {
        ScoreRequest request = ScoreRequest.newBuilder().setSessionId(sessionId).build();
        ScoreResponse response = blockingStub.getScores(request);

        System.out.println("\n--- Scores ---");
        for (PlayerScore score : response.getScoresList()) {
            System.out.println(score.getPlayerName() + ": " + score.getScore());
        }
    }

    public static void main(String[] args) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 50051)
                .usePlaintext()
                .build();

        new WordGuessClient(channel).start();
    }
}
