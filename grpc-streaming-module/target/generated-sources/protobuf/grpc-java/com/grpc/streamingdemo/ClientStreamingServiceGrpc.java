package com.grpc.streamingdemo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.57.0)",
    comments = "Source: streaming.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ClientStreamingServiceGrpc {

  private ClientStreamingServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "streamingdemo.ClientStreamingService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.FileChunk,
      com.grpc.streamingdemo.FileUploadStatus> getUploadFileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UploadFile",
      requestType = com.grpc.streamingdemo.FileChunk.class,
      responseType = com.grpc.streamingdemo.FileUploadStatus.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.FileChunk,
      com.grpc.streamingdemo.FileUploadStatus> getUploadFileMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.FileChunk, com.grpc.streamingdemo.FileUploadStatus> getUploadFileMethod;
    if ((getUploadFileMethod = ClientStreamingServiceGrpc.getUploadFileMethod) == null) {
      synchronized (ClientStreamingServiceGrpc.class) {
        if ((getUploadFileMethod = ClientStreamingServiceGrpc.getUploadFileMethod) == null) {
          ClientStreamingServiceGrpc.getUploadFileMethod = getUploadFileMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.FileChunk, com.grpc.streamingdemo.FileUploadStatus>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UploadFile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.FileChunk.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.FileUploadStatus.getDefaultInstance()))
              .setSchemaDescriptor(new ClientStreamingServiceMethodDescriptorSupplier("UploadFile"))
              .build();
        }
      }
    }
    return getUploadFileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.SensorReading,
      com.grpc.streamingdemo.SensorSummary> getSensorDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SensorData",
      requestType = com.grpc.streamingdemo.SensorReading.class,
      responseType = com.grpc.streamingdemo.SensorSummary.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.SensorReading,
      com.grpc.streamingdemo.SensorSummary> getSensorDataMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.SensorReading, com.grpc.streamingdemo.SensorSummary> getSensorDataMethod;
    if ((getSensorDataMethod = ClientStreamingServiceGrpc.getSensorDataMethod) == null) {
      synchronized (ClientStreamingServiceGrpc.class) {
        if ((getSensorDataMethod = ClientStreamingServiceGrpc.getSensorDataMethod) == null) {
          ClientStreamingServiceGrpc.getSensorDataMethod = getSensorDataMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.SensorReading, com.grpc.streamingdemo.SensorSummary>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SensorData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.SensorReading.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.SensorSummary.getDefaultInstance()))
              .setSchemaDescriptor(new ClientStreamingServiceMethodDescriptorSupplier("SensorData"))
              .build();
        }
      }
    }
    return getSensorDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.Transaction,
      com.grpc.streamingdemo.TransactionSummary> getBatchTransactionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BatchTransactions",
      requestType = com.grpc.streamingdemo.Transaction.class,
      responseType = com.grpc.streamingdemo.TransactionSummary.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.Transaction,
      com.grpc.streamingdemo.TransactionSummary> getBatchTransactionsMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.Transaction, com.grpc.streamingdemo.TransactionSummary> getBatchTransactionsMethod;
    if ((getBatchTransactionsMethod = ClientStreamingServiceGrpc.getBatchTransactionsMethod) == null) {
      synchronized (ClientStreamingServiceGrpc.class) {
        if ((getBatchTransactionsMethod = ClientStreamingServiceGrpc.getBatchTransactionsMethod) == null) {
          ClientStreamingServiceGrpc.getBatchTransactionsMethod = getBatchTransactionsMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.Transaction, com.grpc.streamingdemo.TransactionSummary>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BatchTransactions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.Transaction.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.TransactionSummary.getDefaultInstance()))
              .setSchemaDescriptor(new ClientStreamingServiceMethodDescriptorSupplier("BatchTransactions"))
              .build();
        }
      }
    }
    return getBatchTransactionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.LogEntry,
      com.grpc.streamingdemo.LogIngestStatus> getUploadLogsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UploadLogs",
      requestType = com.grpc.streamingdemo.LogEntry.class,
      responseType = com.grpc.streamingdemo.LogIngestStatus.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.LogEntry,
      com.grpc.streamingdemo.LogIngestStatus> getUploadLogsMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.LogEntry, com.grpc.streamingdemo.LogIngestStatus> getUploadLogsMethod;
    if ((getUploadLogsMethod = ClientStreamingServiceGrpc.getUploadLogsMethod) == null) {
      synchronized (ClientStreamingServiceGrpc.class) {
        if ((getUploadLogsMethod = ClientStreamingServiceGrpc.getUploadLogsMethod) == null) {
          ClientStreamingServiceGrpc.getUploadLogsMethod = getUploadLogsMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.LogEntry, com.grpc.streamingdemo.LogIngestStatus>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UploadLogs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.LogEntry.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.LogIngestStatus.getDefaultInstance()))
              .setSchemaDescriptor(new ClientStreamingServiceMethodDescriptorSupplier("UploadLogs"))
              .build();
        }
      }
    }
    return getUploadLogsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.VideoFrame,
      com.grpc.streamingdemo.VideoUploadStatus> getUploadVideoFramesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UploadVideoFrames",
      requestType = com.grpc.streamingdemo.VideoFrame.class,
      responseType = com.grpc.streamingdemo.VideoUploadStatus.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.VideoFrame,
      com.grpc.streamingdemo.VideoUploadStatus> getUploadVideoFramesMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.VideoFrame, com.grpc.streamingdemo.VideoUploadStatus> getUploadVideoFramesMethod;
    if ((getUploadVideoFramesMethod = ClientStreamingServiceGrpc.getUploadVideoFramesMethod) == null) {
      synchronized (ClientStreamingServiceGrpc.class) {
        if ((getUploadVideoFramesMethod = ClientStreamingServiceGrpc.getUploadVideoFramesMethod) == null) {
          ClientStreamingServiceGrpc.getUploadVideoFramesMethod = getUploadVideoFramesMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.VideoFrame, com.grpc.streamingdemo.VideoUploadStatus>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UploadVideoFrames"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.VideoFrame.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.VideoUploadStatus.getDefaultInstance()))
              .setSchemaDescriptor(new ClientStreamingServiceMethodDescriptorSupplier("UploadVideoFrames"))
              .build();
        }
      }
    }
    return getUploadVideoFramesMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ClientStreamingServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ClientStreamingServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ClientStreamingServiceStub>() {
        @java.lang.Override
        public ClientStreamingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ClientStreamingServiceStub(channel, callOptions);
        }
      };
    return ClientStreamingServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ClientStreamingServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ClientStreamingServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ClientStreamingServiceBlockingStub>() {
        @java.lang.Override
        public ClientStreamingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ClientStreamingServiceBlockingStub(channel, callOptions);
        }
      };
    return ClientStreamingServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ClientStreamingServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ClientStreamingServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ClientStreamingServiceFutureStub>() {
        @java.lang.Override
        public ClientStreamingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ClientStreamingServiceFutureStub(channel, callOptions);
        }
      };
    return ClientStreamingServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default io.grpc.stub.StreamObserver<com.grpc.streamingdemo.FileChunk> uploadFile(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.FileUploadStatus> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getUploadFileMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.grpc.streamingdemo.SensorReading> sensorData(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.SensorSummary> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getSensorDataMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.grpc.streamingdemo.Transaction> batchTransactions(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.TransactionSummary> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getBatchTransactionsMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.grpc.streamingdemo.LogEntry> uploadLogs(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.LogIngestStatus> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getUploadLogsMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.grpc.streamingdemo.VideoFrame> uploadVideoFrames(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.VideoUploadStatus> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getUploadVideoFramesMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ClientStreamingService.
   */
  public static abstract class ClientStreamingServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ClientStreamingServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ClientStreamingService.
   */
  public static final class ClientStreamingServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ClientStreamingServiceStub> {
    private ClientStreamingServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ClientStreamingServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ClientStreamingServiceStub(channel, callOptions);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.grpc.streamingdemo.FileChunk> uploadFile(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.FileUploadStatus> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getUploadFileMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.grpc.streamingdemo.SensorReading> sensorData(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.SensorSummary> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getSensorDataMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.grpc.streamingdemo.Transaction> batchTransactions(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.TransactionSummary> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getBatchTransactionsMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.grpc.streamingdemo.LogEntry> uploadLogs(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.LogIngestStatus> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getUploadLogsMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.grpc.streamingdemo.VideoFrame> uploadVideoFrames(
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.VideoUploadStatus> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getUploadVideoFramesMethod(), getCallOptions()), responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ClientStreamingService.
   */
  public static final class ClientStreamingServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ClientStreamingServiceBlockingStub> {
    private ClientStreamingServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ClientStreamingServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ClientStreamingServiceBlockingStub(channel, callOptions);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ClientStreamingService.
   */
  public static final class ClientStreamingServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ClientStreamingServiceFutureStub> {
    private ClientStreamingServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ClientStreamingServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ClientStreamingServiceFutureStub(channel, callOptions);
    }
  }

  private static final int METHODID_UPLOAD_FILE = 0;
  private static final int METHODID_SENSOR_DATA = 1;
  private static final int METHODID_BATCH_TRANSACTIONS = 2;
  private static final int METHODID_UPLOAD_LOGS = 3;
  private static final int METHODID_UPLOAD_VIDEO_FRAMES = 4;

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
        case METHODID_UPLOAD_FILE:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.uploadFile(
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.FileUploadStatus>) responseObserver);
        case METHODID_SENSOR_DATA:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.sensorData(
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.SensorSummary>) responseObserver);
        case METHODID_BATCH_TRANSACTIONS:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.batchTransactions(
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.TransactionSummary>) responseObserver);
        case METHODID_UPLOAD_LOGS:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.uploadLogs(
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.LogIngestStatus>) responseObserver);
        case METHODID_UPLOAD_VIDEO_FRAMES:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.uploadVideoFrames(
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.VideoUploadStatus>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getUploadFileMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.FileChunk,
              com.grpc.streamingdemo.FileUploadStatus>(
                service, METHODID_UPLOAD_FILE)))
        .addMethod(
          getSensorDataMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.SensorReading,
              com.grpc.streamingdemo.SensorSummary>(
                service, METHODID_SENSOR_DATA)))
        .addMethod(
          getBatchTransactionsMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.Transaction,
              com.grpc.streamingdemo.TransactionSummary>(
                service, METHODID_BATCH_TRANSACTIONS)))
        .addMethod(
          getUploadLogsMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.LogEntry,
              com.grpc.streamingdemo.LogIngestStatus>(
                service, METHODID_UPLOAD_LOGS)))
        .addMethod(
          getUploadVideoFramesMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.VideoFrame,
              com.grpc.streamingdemo.VideoUploadStatus>(
                service, METHODID_UPLOAD_VIDEO_FRAMES)))
        .build();
  }

  private static abstract class ClientStreamingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ClientStreamingServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.grpc.streamingdemo.StreamingProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ClientStreamingService");
    }
  }

  private static final class ClientStreamingServiceFileDescriptorSupplier
      extends ClientStreamingServiceBaseDescriptorSupplier {
    ClientStreamingServiceFileDescriptorSupplier() {}
  }

  private static final class ClientStreamingServiceMethodDescriptorSupplier
      extends ClientStreamingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ClientStreamingServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (ClientStreamingServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ClientStreamingServiceFileDescriptorSupplier())
              .addMethod(getUploadFileMethod())
              .addMethod(getSensorDataMethod())
              .addMethod(getBatchTransactionsMethod())
              .addMethod(getUploadLogsMethod())
              .addMethod(getUploadVideoFramesMethod())
              .build();
        }
      }
    }
    return result;
  }
}
