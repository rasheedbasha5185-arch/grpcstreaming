package com.grpc.server;

import com.grpc.streamingdemo.*;
import io.grpc.stub.StreamObserver;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class ServerStreamingServiceImpl extends ServerStreamingServiceGrpc.ServerStreamingServiceImplBase {

    @Override
    public void streamOrderStatus(OrderRequest request, StreamObserver<OrderStatus> responseObserver) {
        List<String> statuses = java.util.Arrays.asList("PLACED", "PACKED", "SHIPPED", "OUT_FOR_DELIVERY", "DELIVERED");
        for (String s : statuses) {
            responseObserver.onNext(OrderStatus.newBuilder()
                    .setOrderId(request.getOrderId())
                    .setStatus(s)
                    .setTimestamp(System.currentTimeMillis())
                    .build());
            sleep(700);
        }
        responseObserver.onCompleted();
    }

    @Override
    public void streamStockPrices(StockRequest request, StreamObserver<StockPrice> responseObserver) {
        for (int i = 0; i < 10; i++) {
            double price = 100 + ThreadLocalRandom.current().nextDouble() * 50;
            responseObserver.onNext(StockPrice.newBuilder()
                    .setSymbol(request.getSymbol())
                    .setPrice(price)
                    .setTimestamp(System.currentTimeMillis())
                    .build());
            sleep(1000);
        }
        responseObserver.onCompleted();
    }

    @Override
    public void streamWeatherAlerts(WeatherRequest request, StreamObserver<WeatherAlert> responseObserver) {
        String[] alerts = {"HEAVY_RAIN", "WIND_WARNING", "FLOOD_ALERT"};
        for (String a : alerts) {
            responseObserver.onNext(WeatherAlert.newBuilder()
                    .setRegion(request.getRegion())
                    .setAlert(a)
                    .setTimestamp(System.currentTimeMillis())
                    .build());
            sleep(1200);
        }
        responseObserver.onCompleted();
    }

    @Override
    public void streamMatchScores(MatchRequest request, StreamObserver<MatchScore> responseObserver) {
        Random r = new Random();
        int home = 0, away = 0;
        for (int i = 0; i < 6; i++) {
            if (r.nextBoolean()) home++; else away++;
            responseObserver.onNext(MatchScore.newBuilder()
                    .setMatchId(request.getMatchId())
                    .setCommentary("Play update " + i)
                    .setHome(home)
                    .setAway(away)
                    .setTimestamp(System.currentTimeMillis())
                    .build());
            sleep(800);
        }
        responseObserver.onCompleted();
    }

    @Override
    public void streamSystemHealth(HealthRequest request, StreamObserver<HealthMetric> responseObserver) {
        for (int i = 0; i < 8; i++) {
            responseObserver.onNext(HealthMetric.newBuilder()
                    .setComponent(request.getComponent())
                    .setCpu(ThreadLocalRandom.current().nextDouble() * 100)
                    .setMemory(ThreadLocalRandom.current().nextDouble() * 100)
                    .setTimestamp(System.currentTimeMillis())
                    .build());
            sleep(500);
        }
        responseObserver.onCompleted();
    }

    private void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
