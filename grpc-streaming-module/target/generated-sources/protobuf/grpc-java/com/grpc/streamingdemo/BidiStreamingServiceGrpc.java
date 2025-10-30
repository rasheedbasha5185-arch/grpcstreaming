package com.grpc.streamingdemo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.57.0)",
    comments = "Source: streaming.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class BidiStreamingServiceGrpc {

  private BidiStreamingServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "streamingdemo.BidiStreamingService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.ChatMessage,
      com.grpc.streamingdemo.ChatMessage> getChatMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Chat",
      requestType = com.grpc.streamingdemo.ChatMessage.class,
      responseType = com.grpc.streamingdemo.ChatMessage.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.ChatMessage,
      com.grpc.streamingdemo.ChatMessage> getChatMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.ChatMessage, com.grpc.streamingdemo.ChatMessage> getChatMethod;
    if ((getChatMethod = BidiStreamingServiceGrpc.getChatMethod) == null) {
      synchronized (BidiStreamingServiceGrpc.class) {
        if ((getChatMethod = BidiStreamingServiceGrpc.getChatMethod) == null) {
          BidiStreamingServiceGrpc.getChatMethod = getChatMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.ChatMessage, com.grpc.streamingdemo.ChatMessage>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Chat"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.ChatMessage.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.ChatMessage.getDefaultInstance()))
              .setSchemaDescriptor(new BidiStreamingServiceMethodDescriptorSupplier("Chat"))
              .build();
        }
      }
    }
    return getChatMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.GameAction,
      com.grpc.streamingdemo.GameState> getGameStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GameStream",
      requestType = com.grpc.streamingdemo.GameAction.class,
      responseType = com.grpc.streamingdemo.GameState.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.GameAction,
      com.grpc.streamingdemo.GameState> getGameStreamMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.GameAction, com.grpc.streamingdemo.GameState> getGameStreamMethod;
    if ((getGameStreamMethod = BidiStreamingServiceGrpc.getGameStreamMethod) == null) {
      synchronized (BidiStreamingServiceGrpc.class) {
        if ((getGameStreamMethod = BidiStreamingServiceGrpc.getGameStreamMethod) == null) {
          BidiStreamingServiceGrpc.getGameStreamMethod = getGameStreamMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.GameAction, com.grpc.streamingdemo.GameState>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GameStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.GameAction.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.GameState.getDefaultInstance()))
              .setSchemaDescriptor(new BidiStreamingServiceMethodDescriptorSupplier("GameStream"))
              .build();
        }
      }
    }
    return getGameStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.TradeOrder,
      com.grpc.streamingdemo.TradeAck> getTradeStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TradeStream",
      requestType = com.grpc.streamingdemo.TradeOrder.class,
      responseType = com.grpc.streamingdemo.TradeAck.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.TradeOrder,
      com.grpc.streamingdemo.TradeAck> getTradeStreamMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.TradeOrder, com.grpc.streamingdemo.TradeAck> getTradeStreamMethod;
    if ((getTradeStreamMethod = BidiStreamingServiceGrpc.getTradeStreamMethod) == null) {
      synchronized (BidiStreamingServiceGrpc.class) {
        if ((getTradeStreamMethod = BidiStreamingServiceGrpc.getTradeStreamMethod) == null) {
          BidiStreamingServiceGrpc.getTradeStreamMethod = getTradeStreamMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.TradeOrder, com.grpc.streamingdemo.TradeAck>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TradeStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.TradeOrder.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.TradeAck.getDefaultInstance()))
              .setSchemaDescriptor(new BidiStreamingServiceMethodDescriptorSupplier("TradeStream"))
              .build();
        }
      }
    }
    return getTradeStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.AudioFrame,
      com.grpc.streamingdemo.Transcription> getLiveInferenceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "LiveInference",
      requestType = com.grpc.streamingdemo.AudioFrame.class,
      responseType = com.grpc.streamingdemo.Transcription.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.AudioFrame,
      com.grpc.streamingdemo.Transcription> getLiveInferenceMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.AudioFrame, com.grpc.streamingdemo.Transcription> getLiveInferenceMethod;
    if ((getLiveInferenceMethod = BidiStreamingServiceGrpc.getLiveInferenceMethod) == null) {
      synchronized (BidiStreamingServiceGrpc.class) {
        if ((getLiveInferenceMethod = BidiStreamingServiceGrpc.getLiveInferenceMethod) == null) {
          BidiStreamingServiceGrpc.getLiveInferenceMethod = getLiveInferenceMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.AudioFrame, com.grpc.streamingdemo.Transcription>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "LiveInference"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.AudioFrame.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.Transcription.getDefaultInstance()))
              .setSchemaDescriptor(new BidiStreamingServiceMethodDescriptorSupplier("LiveInference"))
              .build();
        }
      }
    }
    return getLiveInferenceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.EditOperation,
      com.grpc.streamingdemo.EditOperation> getCollaborativeEditsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CollaborativeEdits",
      requestType = com.grpc.streamingdemo.EditOperation.class,
      responseType = com.grpc.streamingdemo.EditOperation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.EditOperation,
      com.grpc.streamingdemo.EditOperation> getCollaborativeEditsMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.EditOperation, com.grpc.streamingdemo.EditOperation> getCollaborativeEditsMethod;
    if ((getCollaborativeEditsMethod = BidiStreamingServiceGrpc.getCollaborativeEditsMethod) == null) {
      synchronized (BidiStreamingServiceGrpc.class) {
        if ((getCollaborativeEditsMethod = BidiStreamingServiceGrpc.getCollaborativeEditsMethod) == null) {
          BidiStreamingServiceGrpc.getCollaborativeEditsMethod = getCollaborativeEditsMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.EditOperation, com.grpc.streamingdemo.EditOperation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CollaborativeEdits"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.EditOperation.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.EditOperation.getDefaultInstance()))
              .setSchemaDescriptor(new BidiStreamingServiceMethodDescriptorSupplier("CollaborativeEdits"))
              .build();
        }
      }
    }
    return getCollaborativeEditsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BidiStreamingServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BidiStreamingServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BidiStreamingServiceStub>() {
        @java.lang.Override
        public BidiStreamingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BidiStreamingServiceStub(channel, callOptions);
        }
      };
    return BidiStreamingServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BidiStreamingServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BidiStreamingServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BidiStreamingServiceBlockingStub>() {
        @java.lang.Override
        public BidiStreamingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BidiStreamingServiceBlockingStub(channel, callOptions);
        }
      };
    return BidiStreamingServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BidiStreamingServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BidiStreamingServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BidiStreamingServiceFutureStub>() {
        @java.lang.Override
        public BidiStreamingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BidiStreamingServiceFutureStub(channel, callOptions);
        }
      };
    return BidiStreamingServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default io.grpc.stub.StreamObserver<com.grpc.streamingdemo.ChatMessage> chat(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.ChatMessage> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getChatMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.grpc.streamingdemo.GameAction> gameStream(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.GameState> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getGameStreamMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.grpc.streamingdemo.TradeOrder> tradeStream(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.TradeAck> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getTradeStreamMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.grpc.streamingdemo.AudioFrame> liveInference(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.Transcription> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getLiveInferenceMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.grpc.streamingdemo.EditOperation> collaborativeEdits(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.EditOperation> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getCollaborativeEditsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service BidiStreamingService.
   */
  public static abstract class BidiStreamingServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return BidiStreamingServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service BidiStreamingService.
   */
  public static final class BidiStreamingServiceStub
      extends io.grpc.stub.AbstractAsyncStub<BidiStreamingServiceStub> {
    private BidiStreamingServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BidiStreamingServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BidiStreamingServiceStub(channel, callOptions);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.grpc.streamingdemo.ChatMessage> chat(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.ChatMessage> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getChatMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.grpc.streamingdemo.GameAction> gameStream(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.GameState> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getGameStreamMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.grpc.streamingdemo.TradeOrder> tradeStream(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.TradeAck> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getTradeStreamMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.grpc.streamingdemo.AudioFrame> liveInference(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.Transcription> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getLiveInferenceMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.grpc.streamingdemo.EditOperation> collaborativeEdits(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.EditOperation> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getCollaborativeEditsMethod(), getCallOptions()), responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service BidiStreamingService.
   */
  public static final class BidiStreamingServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<BidiStreamingServiceBlockingStub> {
    private BidiStreamingServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BidiStreamingServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BidiStreamingServiceBlockingStub(channel, callOptions);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service BidiStreamingService.
   */
  public static final class BidiStreamingServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<BidiStreamingServiceFutureStub> {
    private BidiStreamingServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BidiStreamingServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BidiStreamingServiceFutureStub(channel, callOptions);
    }
  }

  private static final int METHODID_CHAT = 0;
  private static final int METHODID_GAME_STREAM = 1;
  private static final int METHODID_TRADE_STREAM = 2;
  private static final int METHODID_LIVE_INFERENCE = 3;
  private static final int METHODID_COLLABORATIVE_EDITS = 4;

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
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CHAT:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.chat(
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.ChatMessage>) responseObserver);
        case METHODID_GAME_STREAM:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.gameStream(
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.GameState>) responseObserver);
        case METHODID_TRADE_STREAM:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.tradeStream(
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.TradeAck>) responseObserver);
        case METHODID_LIVE_INFERENCE:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.liveInference(
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.Transcription>) responseObserver);
        case METHODID_COLLABORATIVE_EDITS:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.collaborativeEdits(
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.EditOperation>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getChatMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.ChatMessage,
              com.grpc.streamingdemo.ChatMessage>(
                service, METHODID_CHAT)))
        .addMethod(
          getGameStreamMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.GameAction,
              com.grpc.streamingdemo.GameState>(
                service, METHODID_GAME_STREAM)))
        .addMethod(
          getTradeStreamMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.TradeOrder,
              com.grpc.streamingdemo.TradeAck>(
                service, METHODID_TRADE_STREAM)))
        .addMethod(
          getLiveInferenceMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.AudioFrame,
              com.grpc.streamingdemo.Transcription>(
                service, METHODID_LIVE_INFERENCE)))
        .addMethod(
          getCollaborativeEditsMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.EditOperation,
              com.grpc.streamingdemo.EditOperation>(
                service, METHODID_COLLABORATIVE_EDITS)))
        .build();
  }

  private static abstract class BidiStreamingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BidiStreamingServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.grpc.streamingdemo.StreamingProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BidiStreamingService");
    }
  }

  private static final class BidiStreamingServiceFileDescriptorSupplier
      extends BidiStreamingServiceBaseDescriptorSupplier {
    BidiStreamingServiceFileDescriptorSupplier() {}
  }

  private static final class BidiStreamingServiceMethodDescriptorSupplier
      extends BidiStreamingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    BidiStreamingServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (BidiStreamingServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BidiStreamingServiceFileDescriptorSupplier())
              .addMethod(getChatMethod())
              .addMethod(getGameStreamMethod())
              .addMethod(getTradeStreamMethod())
              .addMethod(getLiveInferenceMethod())
              .addMethod(getCollaborativeEditsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
