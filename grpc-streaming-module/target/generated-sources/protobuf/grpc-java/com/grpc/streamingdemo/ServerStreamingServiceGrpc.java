package com.grpc.streamingdemo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.57.0)",
    comments = "Source: streaming.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ServerStreamingServiceGrpc {

  private ServerStreamingServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "streamingdemo.ServerStreamingService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.OrderRequest,
      com.grpc.streamingdemo.OrderStatus> getStreamOrderStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamOrderStatus",
      requestType = com.grpc.streamingdemo.OrderRequest.class,
      responseType = com.grpc.streamingdemo.OrderStatus.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.OrderRequest,
      com.grpc.streamingdemo.OrderStatus> getStreamOrderStatusMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.OrderRequest, com.grpc.streamingdemo.OrderStatus> getStreamOrderStatusMethod;
    if ((getStreamOrderStatusMethod = ServerStreamingServiceGrpc.getStreamOrderStatusMethod) == null) {
      synchronized (ServerStreamingServiceGrpc.class) {
        if ((getStreamOrderStatusMethod = ServerStreamingServiceGrpc.getStreamOrderStatusMethod) == null) {
          ServerStreamingServiceGrpc.getStreamOrderStatusMethod = getStreamOrderStatusMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.OrderRequest, com.grpc.streamingdemo.OrderStatus>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamOrderStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.OrderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.OrderStatus.getDefaultInstance()))
              .setSchemaDescriptor(new ServerStreamingServiceMethodDescriptorSupplier("StreamOrderStatus"))
              .build();
        }
      }
    }
    return getStreamOrderStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.StockRequest,
      com.grpc.streamingdemo.StockPrice> getStreamStockPricesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamStockPrices",
      requestType = com.grpc.streamingdemo.StockRequest.class,
      responseType = com.grpc.streamingdemo.StockPrice.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.StockRequest,
      com.grpc.streamingdemo.StockPrice> getStreamStockPricesMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.StockRequest, com.grpc.streamingdemo.StockPrice> getStreamStockPricesMethod;
    if ((getStreamStockPricesMethod = ServerStreamingServiceGrpc.getStreamStockPricesMethod) == null) {
      synchronized (ServerStreamingServiceGrpc.class) {
        if ((getStreamStockPricesMethod = ServerStreamingServiceGrpc.getStreamStockPricesMethod) == null) {
          ServerStreamingServiceGrpc.getStreamStockPricesMethod = getStreamStockPricesMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.StockRequest, com.grpc.streamingdemo.StockPrice>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamStockPrices"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.StockRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.StockPrice.getDefaultInstance()))
              .setSchemaDescriptor(new ServerStreamingServiceMethodDescriptorSupplier("StreamStockPrices"))
              .build();
        }
      }
    }
    return getStreamStockPricesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.WeatherRequest,
      com.grpc.streamingdemo.WeatherAlert> getStreamWeatherAlertsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamWeatherAlerts",
      requestType = com.grpc.streamingdemo.WeatherRequest.class,
      responseType = com.grpc.streamingdemo.WeatherAlert.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.WeatherRequest,
      com.grpc.streamingdemo.WeatherAlert> getStreamWeatherAlertsMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.WeatherRequest, com.grpc.streamingdemo.WeatherAlert> getStreamWeatherAlertsMethod;
    if ((getStreamWeatherAlertsMethod = ServerStreamingServiceGrpc.getStreamWeatherAlertsMethod) == null) {
      synchronized (ServerStreamingServiceGrpc.class) {
        if ((getStreamWeatherAlertsMethod = ServerStreamingServiceGrpc.getStreamWeatherAlertsMethod) == null) {
          ServerStreamingServiceGrpc.getStreamWeatherAlertsMethod = getStreamWeatherAlertsMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.WeatherRequest, com.grpc.streamingdemo.WeatherAlert>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamWeatherAlerts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.WeatherRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.WeatherAlert.getDefaultInstance()))
              .setSchemaDescriptor(new ServerStreamingServiceMethodDescriptorSupplier("StreamWeatherAlerts"))
              .build();
        }
      }
    }
    return getStreamWeatherAlertsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.MatchRequest,
      com.grpc.streamingdemo.MatchScore> getStreamMatchScoresMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamMatchScores",
      requestType = com.grpc.streamingdemo.MatchRequest.class,
      responseType = com.grpc.streamingdemo.MatchScore.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.MatchRequest,
      com.grpc.streamingdemo.MatchScore> getStreamMatchScoresMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.MatchRequest, com.grpc.streamingdemo.MatchScore> getStreamMatchScoresMethod;
    if ((getStreamMatchScoresMethod = ServerStreamingServiceGrpc.getStreamMatchScoresMethod) == null) {
      synchronized (ServerStreamingServiceGrpc.class) {
        if ((getStreamMatchScoresMethod = ServerStreamingServiceGrpc.getStreamMatchScoresMethod) == null) {
          ServerStreamingServiceGrpc.getStreamMatchScoresMethod = getStreamMatchScoresMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.MatchRequest, com.grpc.streamingdemo.MatchScore>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamMatchScores"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.MatchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.MatchScore.getDefaultInstance()))
              .setSchemaDescriptor(new ServerStreamingServiceMethodDescriptorSupplier("StreamMatchScores"))
              .build();
        }
      }
    }
    return getStreamMatchScoresMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.grpc.streamingdemo.HealthRequest,
      com.grpc.streamingdemo.HealthMetric> getStreamSystemHealthMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamSystemHealth",
      requestType = com.grpc.streamingdemo.HealthRequest.class,
      responseType = com.grpc.streamingdemo.HealthMetric.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.grpc.streamingdemo.HealthRequest,
      com.grpc.streamingdemo.HealthMetric> getStreamSystemHealthMethod() {
    io.grpc.MethodDescriptor<com.grpc.streamingdemo.HealthRequest, com.grpc.streamingdemo.HealthMetric> getStreamSystemHealthMethod;
    if ((getStreamSystemHealthMethod = ServerStreamingServiceGrpc.getStreamSystemHealthMethod) == null) {
      synchronized (ServerStreamingServiceGrpc.class) {
        if ((getStreamSystemHealthMethod = ServerStreamingServiceGrpc.getStreamSystemHealthMethod) == null) {
          ServerStreamingServiceGrpc.getStreamSystemHealthMethod = getStreamSystemHealthMethod =
              io.grpc.MethodDescriptor.<com.grpc.streamingdemo.HealthRequest, com.grpc.streamingdemo.HealthMetric>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamSystemHealth"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.HealthRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.grpc.streamingdemo.HealthMetric.getDefaultInstance()))
              .setSchemaDescriptor(new ServerStreamingServiceMethodDescriptorSupplier("StreamSystemHealth"))
              .build();
        }
      }
    }
    return getStreamSystemHealthMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ServerStreamingServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServerStreamingServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServerStreamingServiceStub>() {
        @java.lang.Override
        public ServerStreamingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServerStreamingServiceStub(channel, callOptions);
        }
      };
    return ServerStreamingServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ServerStreamingServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServerStreamingServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServerStreamingServiceBlockingStub>() {
        @java.lang.Override
        public ServerStreamingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServerStreamingServiceBlockingStub(channel, callOptions);
        }
      };
    return ServerStreamingServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ServerStreamingServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServerStreamingServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServerStreamingServiceFutureStub>() {
        @java.lang.Override
        public ServerStreamingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServerStreamingServiceFutureStub(channel, callOptions);
        }
      };
    return ServerStreamingServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void streamOrderStatus(com.grpc.streamingdemo.OrderRequest request,
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.OrderStatus> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamOrderStatusMethod(), responseObserver);
    }

    /**
     */
    default void streamStockPrices(com.grpc.streamingdemo.StockRequest request,
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.StockPrice> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamStockPricesMethod(), responseObserver);
    }

    /**
     */
    default void streamWeatherAlerts(com.grpc.streamingdemo.WeatherRequest request,
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.WeatherAlert> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamWeatherAlertsMethod(), responseObserver);
    }

    /**
     */
    default void streamMatchScores(com.grpc.streamingdemo.MatchRequest request,
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.MatchScore> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamMatchScoresMethod(), responseObserver);
    }

    /**
     */
    default void streamSystemHealth(com.grpc.streamingdemo.HealthRequest request,
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.HealthMetric> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamSystemHealthMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ServerStreamingService.
   */
  public static abstract class ServerStreamingServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ServerStreamingServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ServerStreamingService.
   */
  public static final class ServerStreamingServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ServerStreamingServiceStub> {
    private ServerStreamingServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServerStreamingServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServerStreamingServiceStub(channel, callOptions);
    }

    /**
     */
    public void streamOrderStatus(com.grpc.streamingdemo.OrderRequest request,
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.OrderStatus> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamOrderStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void streamStockPrices(com.grpc.streamingdemo.StockRequest request,
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.StockPrice> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamStockPricesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void streamWeatherAlerts(com.grpc.streamingdemo.WeatherRequest request,
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.WeatherAlert> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamWeatherAlertsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void streamMatchScores(com.grpc.streamingdemo.MatchRequest request,
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.MatchScore> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamMatchScoresMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void streamSystemHealth(com.grpc.streamingdemo.HealthRequest request,
        io.grpc.stub.StreamObserver<com.grpc.streamingdemo.HealthMetric> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamSystemHealthMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ServerStreamingService.
   */
  public static final class ServerStreamingServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ServerStreamingServiceBlockingStub> {
    private ServerStreamingServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServerStreamingServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServerStreamingServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public java.util.Iterator<com.grpc.streamingdemo.OrderStatus> streamOrderStatus(
        com.grpc.streamingdemo.OrderRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamOrderStatusMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.grpc.streamingdemo.StockPrice> streamStockPrices(
        com.grpc.streamingdemo.StockRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamStockPricesMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.grpc.streamingdemo.WeatherAlert> streamWeatherAlerts(
        com.grpc.streamingdemo.WeatherRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamWeatherAlertsMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.grpc.streamingdemo.MatchScore> streamMatchScores(
        com.grpc.streamingdemo.MatchRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamMatchScoresMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.grpc.streamingdemo.HealthMetric> streamSystemHealth(
        com.grpc.streamingdemo.HealthRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamSystemHealthMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ServerStreamingService.
   */
  public static final class ServerStreamingServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ServerStreamingServiceFutureStub> {
    private ServerStreamingServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServerStreamingServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServerStreamingServiceFutureStub(channel, callOptions);
    }
  }

  private static final int METHODID_STREAM_ORDER_STATUS = 0;
  private static final int METHODID_STREAM_STOCK_PRICES = 1;
  private static final int METHODID_STREAM_WEATHER_ALERTS = 2;
  private static final int METHODID_STREAM_MATCH_SCORES = 3;
  private static final int METHODID_STREAM_SYSTEM_HEALTH = 4;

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
        case METHODID_STREAM_ORDER_STATUS:
          serviceImpl.streamOrderStatus((com.grpc.streamingdemo.OrderRequest) request,
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.OrderStatus>) responseObserver);
          break;
        case METHODID_STREAM_STOCK_PRICES:
          serviceImpl.streamStockPrices((com.grpc.streamingdemo.StockRequest) request,
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.StockPrice>) responseObserver);
          break;
        case METHODID_STREAM_WEATHER_ALERTS:
          serviceImpl.streamWeatherAlerts((com.grpc.streamingdemo.WeatherRequest) request,
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.WeatherAlert>) responseObserver);
          break;
        case METHODID_STREAM_MATCH_SCORES:
          serviceImpl.streamMatchScores((com.grpc.streamingdemo.MatchRequest) request,
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.MatchScore>) responseObserver);
          break;
        case METHODID_STREAM_SYSTEM_HEALTH:
          serviceImpl.streamSystemHealth((com.grpc.streamingdemo.HealthRequest) request,
              (io.grpc.stub.StreamObserver<com.grpc.streamingdemo.HealthMetric>) responseObserver);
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
          getStreamOrderStatusMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.OrderRequest,
              com.grpc.streamingdemo.OrderStatus>(
                service, METHODID_STREAM_ORDER_STATUS)))
        .addMethod(
          getStreamStockPricesMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.StockRequest,
              com.grpc.streamingdemo.StockPrice>(
                service, METHODID_STREAM_STOCK_PRICES)))
        .addMethod(
          getStreamWeatherAlertsMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.WeatherRequest,
              com.grpc.streamingdemo.WeatherAlert>(
                service, METHODID_STREAM_WEATHER_ALERTS)))
        .addMethod(
          getStreamMatchScoresMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.MatchRequest,
              com.grpc.streamingdemo.MatchScore>(
                service, METHODID_STREAM_MATCH_SCORES)))
        .addMethod(
          getStreamSystemHealthMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.grpc.streamingdemo.HealthRequest,
              com.grpc.streamingdemo.HealthMetric>(
                service, METHODID_STREAM_SYSTEM_HEALTH)))
        .build();
  }

  private static abstract class ServerStreamingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ServerStreamingServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.grpc.streamingdemo.StreamingProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ServerStreamingService");
    }
  }

  private static final class ServerStreamingServiceFileDescriptorSupplier
      extends ServerStreamingServiceBaseDescriptorSupplier {
    ServerStreamingServiceFileDescriptorSupplier() {}
  }

  private static final class ServerStreamingServiceMethodDescriptorSupplier
      extends ServerStreamingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ServerStreamingServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (ServerStreamingServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ServerStreamingServiceFileDescriptorSupplier())
              .addMethod(getStreamOrderStatusMethod())
              .addMethod(getStreamStockPricesMethod())
              .addMethod(getStreamWeatherAlertsMethod())
              .addMethod(getStreamMatchScoresMethod())
              .addMethod(getStreamSystemHealthMethod())
              .build();
        }
      }
    }
    return result;
  }
}
