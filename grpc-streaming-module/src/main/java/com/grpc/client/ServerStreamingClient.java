package com.grpc.client;

import com.grpc.streamingdemo.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class ServerStreamingClient {

    public static void main(String[] args) throws InterruptedException {
        // 1️⃣ Create channel and stub
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 50051)
                .usePlaintext()
                .build();

        ServerStreamingServiceGrpc.ServerStreamingServiceBlockingStub stub =
                ServerStreamingServiceGrpc.newBlockingStub(channel);

        System.out.println("==============================================");
        System.out.println("        🟢 SERVER STREAMING CLIENT STARTED     ");
        System.out.println("==============================================");

        // Run all 5 streaming examples
        streamOrderStatus(stub);
        streamStockPrices(stub);
        streamWeatherAlerts(stub);
        streamMatchScores(stub);
        streamSystemHealth(stub);

        System.out.println("\n✅ All 5 Server Streaming scenarios completed successfully!");

        channel.shutdownNow();
    }

    // ----------------------------------------------------------------
    // [1] ORDER STATUS STREAM
    // ----------------------------------------------------------------
    private static void streamOrderStatus(ServerStreamingServiceGrpc.ServerStreamingServiceBlockingStub stub) {
        System.out.println("\n--- [1] Server Streaming: Order Status Updates ---");
        OrderRequest request = OrderRequest.newBuilder().setOrderId("ORD1001").build();

        stub.streamOrderStatus(request).forEachRemaining(response ->
                System.out.println("Order Update: " + response.getStatus() +
                        " | Timestamp: " + response.getTimestamp()));
    }

    // ----------------------------------------------------------------
    // [2] STOCK PRICE STREAM
    // ----------------------------------------------------------------
    private static void streamStockPrices(ServerStreamingServiceGrpc.ServerStreamingServiceBlockingStub stub) {
        System.out.println("\n--- [2] Server Streaming: Stock Prices ---");
        StockRequest req = StockRequest.newBuilder().setSymbol("AAPL").build();

        stub.streamStockPrices(req).forEachRemaining(response ->
                System.out.println("Stock: " + response.getSymbol() +
                        " | Price: " + String.format("%.2f", response.getPrice()) +
                        " | Time: " + response.getTimestamp()));
    }

    // ----------------------------------------------------------------
    // [3] WEATHER ALERTS STREAM
    // ----------------------------------------------------------------
    private static void streamWeatherAlerts(ServerStreamingServiceGrpc.ServerStreamingServiceBlockingStub stub) {
        System.out.println("\n--- [3] Server Streaming: Weather Alerts ---");
        WeatherRequest req = WeatherRequest.newBuilder().setRegion("Bangalore").build();

        stub.streamWeatherAlerts(req).forEachRemaining(response ->
                System.out.println("Region: " + response.getRegion() +
                        " | Alert: " + response.getAlert() +
                        " | Time: " + response.getTimestamp()));
    }

    // ----------------------------------------------------------------
    // [4] MATCH SCORE UPDATES STREAM
    // ----------------------------------------------------------------
    private static void streamMatchScores(ServerStreamingServiceGrpc.ServerStreamingServiceBlockingStub stub) {
        System.out.println("\n--- [4] Server Streaming: Match Scores ---");
        MatchRequest req = MatchRequest.newBuilder().setMatchId("INDvAUS").build();

        stub.streamMatchScores(req).forEachRemaining(response ->
                System.out.println("Match: " + response.getMatchId() +
                        " | Commentary: " + response.getCommentary() +
                        " | Score: " + response.getHome() + "-" + response.getAway() +
                        " | Time: " + response.getTimestamp()));
    }

    // ----------------------------------------------------------------
    // [5] SYSTEM HEALTH METRICS STREAM
    // ----------------------------------------------------------------
    private static void streamSystemHealth(ServerStreamingServiceGrpc.ServerStreamingServiceBlockingStub stub) {
        System.out.println("\n--- [5] Server Streaming: System Health Monitor ---");
        HealthRequest req = HealthRequest.newBuilder().setComponent("Database").build();

        stub.streamSystemHealth(req).forEachRemaining(response ->
                System.out.println("Component: " + response.getComponent() +
                        " | CPU: " + String.format("%.2f", response.getCpu()) + "%" +
                        " | Memory: " + String.format("%.2f", response.getMemory()) + "%" +
                        " | Time: " + response.getTimestamp()));
    }
}
