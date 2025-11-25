package com.wordguess.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.58.0)",
    comments = "Source: wordguess.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class WordGuessServiceGrpc {

  private WordGuessServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "wordguess.WordGuessService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.wordguess.grpc.RegisterRequest,
      com.wordguess.grpc.RegisterResponse> getRegisterPlayerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RegisterPlayer",
      requestType = com.wordguess.grpc.RegisterRequest.class,
      responseType = com.wordguess.grpc.RegisterResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.wordguess.grpc.RegisterRequest,
      com.wordguess.grpc.RegisterResponse> getRegisterPlayerMethod() {
    io.grpc.MethodDescriptor<com.wordguess.grpc.RegisterRequest, com.wordguess.grpc.RegisterResponse> getRegisterPlayerMethod;
    if ((getRegisterPlayerMethod = WordGuessServiceGrpc.getRegisterPlayerMethod) == null) {
      synchronized (WordGuessServiceGrpc.class) {
        if ((getRegisterPlayerMethod = WordGuessServiceGrpc.getRegisterPlayerMethod) == null) {
          WordGuessServiceGrpc.getRegisterPlayerMethod = getRegisterPlayerMethod =
              io.grpc.MethodDescriptor.<com.wordguess.grpc.RegisterRequest, com.wordguess.grpc.RegisterResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RegisterPlayer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.wordguess.grpc.RegisterRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.wordguess.grpc.RegisterResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WordGuessServiceMethodDescriptorSupplier("RegisterPlayer"))
              .build();
        }
      }
    }
    return getRegisterPlayerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.wordguess.grpc.MatrixRequest,
      com.wordguess.grpc.MatrixResponse> getGetMatrixMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMatrix",
      requestType = com.wordguess.grpc.MatrixRequest.class,
      responseType = com.wordguess.grpc.MatrixResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.wordguess.grpc.MatrixRequest,
      com.wordguess.grpc.MatrixResponse> getGetMatrixMethod() {
    io.grpc.MethodDescriptor<com.wordguess.grpc.MatrixRequest, com.wordguess.grpc.MatrixResponse> getGetMatrixMethod;
    if ((getGetMatrixMethod = WordGuessServiceGrpc.getGetMatrixMethod) == null) {
      synchronized (WordGuessServiceGrpc.class) {
        if ((getGetMatrixMethod = WordGuessServiceGrpc.getGetMatrixMethod) == null) {
          WordGuessServiceGrpc.getGetMatrixMethod = getGetMatrixMethod =
              io.grpc.MethodDescriptor.<com.wordguess.grpc.MatrixRequest, com.wordguess.grpc.MatrixResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMatrix"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.wordguess.grpc.MatrixRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.wordguess.grpc.MatrixResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WordGuessServiceMethodDescriptorSupplier("GetMatrix"))
              .build();
        }
      }
    }
    return getGetMatrixMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.wordguess.grpc.StreamRequest,
      com.wordguess.grpc.GameUpdate> getStreamGameUpdatesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamGameUpdates",
      requestType = com.wordguess.grpc.StreamRequest.class,
      responseType = com.wordguess.grpc.GameUpdate.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.wordguess.grpc.StreamRequest,
      com.wordguess.grpc.GameUpdate> getStreamGameUpdatesMethod() {
    io.grpc.MethodDescriptor<com.wordguess.grpc.StreamRequest, com.wordguess.grpc.GameUpdate> getStreamGameUpdatesMethod;
    if ((getStreamGameUpdatesMethod = WordGuessServiceGrpc.getStreamGameUpdatesMethod) == null) {
      synchronized (WordGuessServiceGrpc.class) {
        if ((getStreamGameUpdatesMethod = WordGuessServiceGrpc.getStreamGameUpdatesMethod) == null) {
          WordGuessServiceGrpc.getStreamGameUpdatesMethod = getStreamGameUpdatesMethod =
              io.grpc.MethodDescriptor.<com.wordguess.grpc.StreamRequest, com.wordguess.grpc.GameUpdate>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamGameUpdates"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.wordguess.grpc.StreamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.wordguess.grpc.GameUpdate.getDefaultInstance()))
              .setSchemaDescriptor(new WordGuessServiceMethodDescriptorSupplier("StreamGameUpdates"))
              .build();
        }
      }
    }
    return getStreamGameUpdatesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.wordguess.grpc.GuessRequest,
      com.wordguess.grpc.GuessResponse> getSubmitGuessMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SubmitGuess",
      requestType = com.wordguess.grpc.GuessRequest.class,
      responseType = com.wordguess.grpc.GuessResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.wordguess.grpc.GuessRequest,
      com.wordguess.grpc.GuessResponse> getSubmitGuessMethod() {
    io.grpc.MethodDescriptor<com.wordguess.grpc.GuessRequest, com.wordguess.grpc.GuessResponse> getSubmitGuessMethod;
    if ((getSubmitGuessMethod = WordGuessServiceGrpc.getSubmitGuessMethod) == null) {
      synchronized (WordGuessServiceGrpc.class) {
        if ((getSubmitGuessMethod = WordGuessServiceGrpc.getSubmitGuessMethod) == null) {
          WordGuessServiceGrpc.getSubmitGuessMethod = getSubmitGuessMethod =
              io.grpc.MethodDescriptor.<com.wordguess.grpc.GuessRequest, com.wordguess.grpc.GuessResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SubmitGuess"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.wordguess.grpc.GuessRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.wordguess.grpc.GuessResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WordGuessServiceMethodDescriptorSupplier("SubmitGuess"))
              .build();
        }
      }
    }
    return getSubmitGuessMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.wordguess.grpc.ScoreRequest,
      com.wordguess.grpc.ScoreResponse> getGetScoresMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetScores",
      requestType = com.wordguess.grpc.ScoreRequest.class,
      responseType = com.wordguess.grpc.ScoreResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.wordguess.grpc.ScoreRequest,
      com.wordguess.grpc.ScoreResponse> getGetScoresMethod() {
    io.grpc.MethodDescriptor<com.wordguess.grpc.ScoreRequest, com.wordguess.grpc.ScoreResponse> getGetScoresMethod;
    if ((getGetScoresMethod = WordGuessServiceGrpc.getGetScoresMethod) == null) {
      synchronized (WordGuessServiceGrpc.class) {
        if ((getGetScoresMethod = WordGuessServiceGrpc.getGetScoresMethod) == null) {
          WordGuessServiceGrpc.getGetScoresMethod = getGetScoresMethod =
              io.grpc.MethodDescriptor.<com.wordguess.grpc.ScoreRequest, com.wordguess.grpc.ScoreResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetScores"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.wordguess.grpc.ScoreRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.wordguess.grpc.ScoreResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WordGuessServiceMethodDescriptorSupplier("GetScores"))
              .build();
        }
      }
    }
    return getGetScoresMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static WordGuessServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WordGuessServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WordGuessServiceStub>() {
        @java.lang.Override
        public WordGuessServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WordGuessServiceStub(channel, callOptions);
        }
      };
    return WordGuessServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static WordGuessServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WordGuessServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WordGuessServiceBlockingStub>() {
        @java.lang.Override
        public WordGuessServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WordGuessServiceBlockingStub(channel, callOptions);
        }
      };
    return WordGuessServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static WordGuessServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WordGuessServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WordGuessServiceFutureStub>() {
        @java.lang.Override
        public WordGuessServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WordGuessServiceFutureStub(channel, callOptions);
        }
      };
    return WordGuessServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void registerPlayer(com.wordguess.grpc.RegisterRequest request,
        io.grpc.stub.StreamObserver<com.wordguess.grpc.RegisterResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRegisterPlayerMethod(), responseObserver);
    }

    /**
     */
    default void getMatrix(com.wordguess.grpc.MatrixRequest request,
        io.grpc.stub.StreamObserver<com.wordguess.grpc.MatrixResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMatrixMethod(), responseObserver);
    }

    /**
     */
    default void streamGameUpdates(com.wordguess.grpc.StreamRequest request,
        io.grpc.stub.StreamObserver<com.wordguess.grpc.GameUpdate> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamGameUpdatesMethod(), responseObserver);
    }

    /**
     */
    default void submitGuess(com.wordguess.grpc.GuessRequest request,
        io.grpc.stub.StreamObserver<com.wordguess.grpc.GuessResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubmitGuessMethod(), responseObserver);
    }

    /**
     */
    default void getScores(com.wordguess.grpc.ScoreRequest request,
        io.grpc.stub.StreamObserver<com.wordguess.grpc.ScoreResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetScoresMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service WordGuessService.
   */
  public static abstract class WordGuessServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return WordGuessServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service WordGuessService.
   */
  public static final class WordGuessServiceStub
      extends io.grpc.stub.AbstractAsyncStub<WordGuessServiceStub> {
    private WordGuessServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WordGuessServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WordGuessServiceStub(channel, callOptions);
    }

    /**
     */
    public void registerPlayer(com.wordguess.grpc.RegisterRequest request,
        io.grpc.stub.StreamObserver<com.wordguess.grpc.RegisterResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRegisterPlayerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getMatrix(com.wordguess.grpc.MatrixRequest request,
        io.grpc.stub.StreamObserver<com.wordguess.grpc.MatrixResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMatrixMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void streamGameUpdates(com.wordguess.grpc.StreamRequest request,
        io.grpc.stub.StreamObserver<com.wordguess.grpc.GameUpdate> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamGameUpdatesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void submitGuess(com.wordguess.grpc.GuessRequest request,
        io.grpc.stub.StreamObserver<com.wordguess.grpc.GuessResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSubmitGuessMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getScores(com.wordguess.grpc.ScoreRequest request,
        io.grpc.stub.StreamObserver<com.wordguess.grpc.ScoreResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetScoresMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service WordGuessService.
   */
  public static final class WordGuessServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<WordGuessServiceBlockingStub> {
    private WordGuessServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WordGuessServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WordGuessServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.wordguess.grpc.RegisterResponse registerPlayer(com.wordguess.grpc.RegisterRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRegisterPlayerMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.wordguess.grpc.MatrixResponse getMatrix(com.wordguess.grpc.MatrixRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMatrixMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.wordguess.grpc.GameUpdate> streamGameUpdates(
        com.wordguess.grpc.StreamRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamGameUpdatesMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.wordguess.grpc.GuessResponse submitGuess(com.wordguess.grpc.GuessRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSubmitGuessMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.wordguess.grpc.ScoreResponse getScores(com.wordguess.grpc.ScoreRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetScoresMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service WordGuessService.
   */
  public static final class WordGuessServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<WordGuessServiceFutureStub> {
    private WordGuessServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WordGuessServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WordGuessServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.wordguess.grpc.RegisterResponse> registerPlayer(
        com.wordguess.grpc.RegisterRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRegisterPlayerMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.wordguess.grpc.MatrixResponse> getMatrix(
        com.wordguess.grpc.MatrixRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMatrixMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.wordguess.grpc.GuessResponse> submitGuess(
        com.wordguess.grpc.GuessRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSubmitGuessMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.wordguess.grpc.ScoreResponse> getScores(
        com.wordguess.grpc.ScoreRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetScoresMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_REGISTER_PLAYER = 0;
  private static final int METHODID_GET_MATRIX = 1;
  private static final int METHODID_STREAM_GAME_UPDATES = 2;
  private static final int METHODID_SUBMIT_GUESS = 3;
  private static final int METHODID_GET_SCORES = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_REGISTER_PLAYER:
          serviceImpl.registerPlayer((com.wordguess.grpc.RegisterRequest) request,
              (io.grpc.stub.StreamObserver<com.wordguess.grpc.RegisterResponse>) responseObserver);
          break;
        case METHODID_GET_MATRIX:
          serviceImpl.getMatrix((com.wordguess.grpc.MatrixRequest) request,
              (io.grpc.stub.StreamObserver<com.wordguess.grpc.MatrixResponse>) responseObserver);
          break;
        case METHODID_STREAM_GAME_UPDATES:
          serviceImpl.streamGameUpdates((com.wordguess.grpc.StreamRequest) request,
              (io.grpc.stub.StreamObserver<com.wordguess.grpc.GameUpdate>) responseObserver);
          break;
        case METHODID_SUBMIT_GUESS:
          serviceImpl.submitGuess((com.wordguess.grpc.GuessRequest) request,
              (io.grpc.stub.StreamObserver<com.wordguess.grpc.GuessResponse>) responseObserver);
          break;
        case METHODID_GET_SCORES:
          serviceImpl.getScores((com.wordguess.grpc.ScoreRequest) request,
              (io.grpc.stub.StreamObserver<com.wordguess.grpc.ScoreResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getRegisterPlayerMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.wordguess.grpc.RegisterRequest,
              com.wordguess.grpc.RegisterResponse>(
                service, METHODID_REGISTER_PLAYER)))
        .addMethod(
          getGetMatrixMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.wordguess.grpc.MatrixRequest,
              com.wordguess.grpc.MatrixResponse>(
                service, METHODID_GET_MATRIX)))
        .addMethod(
          getStreamGameUpdatesMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.wordguess.grpc.StreamRequest,
              com.wordguess.grpc.GameUpdate>(
                service, METHODID_STREAM_GAME_UPDATES)))
        .addMethod(
          getSubmitGuessMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.wordguess.grpc.GuessRequest,
              com.wordguess.grpc.GuessResponse>(
                service, METHODID_SUBMIT_GUESS)))
        .addMethod(
          getGetScoresMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.wordguess.grpc.ScoreRequest,
              com.wordguess.grpc.ScoreResponse>(
                service, METHODID_GET_SCORES)))
        .build();
  }

  private static abstract class WordGuessServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    WordGuessServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.wordguess.grpc.WordGuessProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("WordGuessService");
    }
  }

  private static final class WordGuessServiceFileDescriptorSupplier
      extends WordGuessServiceBaseDescriptorSupplier {
    WordGuessServiceFileDescriptorSupplier() {}
  }

  private static final class WordGuessServiceMethodDescriptorSupplier
      extends WordGuessServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    WordGuessServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (WordGuessServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new WordGuessServiceFileDescriptorSupplier())
              .addMethod(getRegisterPlayerMethod())
              .addMethod(getGetMatrixMethod())
              .addMethod(getStreamGameUpdatesMethod())
              .addMethod(getSubmitGuessMethod())
              .addMethod(getGetScoresMethod())
              .build();
        }
      }
    }
    return result;
  }
}
