package com.grpc.client;

import com.grpc.streamingdemo.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class ClientExamples {

    public static void main(String[] args) throws InterruptedException {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 50051).usePlaintext().build();

        // Server streaming sample: stock prices
        ServerStreamingServiceGrpc.ServerStreamingServiceStub stockStub = ServerStreamingServiceGrpc.newStub(channel);
        stockStub.streamStockPrices(StockRequest.newBuilder().setSymbol("AAPL").build(), new StreamObserver<StockPrice>() {
            @Override public void onNext(StockPrice value) { System.out.println("Stock: " + value.getSymbol() + " -> " + value.getPrice()); }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { System.out.println("Stock stream completed"); }
        });

        // Client streaming sample: sensor data
        ClientStreamingServiceGrpc.ClientStreamingServiceStub sensorStub = ClientStreamingServiceGrpc.newStub(channel);
        final CountDownLatch latch = new CountDownLatch(1);
        StreamObserver<SensorReading> reqObs = sensorStub.sensorData(new StreamObserver<SensorSummary>() {
            @Override public void onNext(SensorSummary value) { System.out.println("Avg temp: " + value.getAverageTemperature()); }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { latch.countDown(); }
        });
        for (int i=0;i<5;i++) {
            reqObs.onNext(SensorReading.newBuilder().setTemperature(20 + i).setTimestamp(System.currentTimeMillis()).build());
        }
        reqObs.onCompleted();

        // Bidirectional sample: chat
        BidiStreamingServiceGrpc.BidiStreamingServiceStub chatStub = BidiStreamingServiceGrpc.newStub(channel);
        StreamObserver<ChatMessage> chatReq = chatStub.chat(new StreamObserver<ChatMessage>() {
            @Override public void onNext(ChatMessage value) { System.out.println("Server: " + value.getMessage()); }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { System.out.println("Chat ended"); }
        });
        chatReq.onNext(ChatMessage.newBuilder().setSender("Client").setMessage("Hello server").setTimestamp(System.currentTimeMillis()).build());
        chatReq.onNext(ChatMessage.newBuilder().setSender("Client").setMessage("Another msg").setTimestamp(System.currentTimeMillis()).build());
        chatReq.onCompleted();

        latch.await(5, TimeUnit.SECONDS);
        channel.shutdownNow();
    }
}
