package com.grpc.client;

import com.grpc.streamingdemo.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import com.google.protobuf.ByteString;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class ClientStreamingClient {

    public static void main(String[] args) throws InterruptedException {
        // 1️⃣ Create channel and stub
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 50051)
                .usePlaintext()
                .build();

        ClientStreamingServiceGrpc.ClientStreamingServiceStub stub =
                ClientStreamingServiceGrpc.newStub(channel);

        System.out.println("==============================================");
        System.out.println("        🟡 CLIENT STREAMING CLIENT STARTED     ");
        System.out.println("==============================================");

        // Run all 5 scenarios sequentially
        uploadFile(stub);
        uploadSensorData(stub);
        batchTransactions(stub);
        uploadLogs(stub);
        uploadVideoFrames(stub);

        System.out.println("\n✅ All 5 Client Streaming scenarios completed successfully!");
        channel.shutdownNow();
    }

    // ----------------------------------------------------------------
    // [6] FILE UPLOAD STREAM
    // ----------------------------------------------------------------
    private static void uploadFile(ClientStreamingServiceGrpc.ClientStreamingServiceStub stub) throws InterruptedException {
        System.out.println("\n--- [6] Client Streaming: File Upload ---");
        CountDownLatch latch = new CountDownLatch(1);

        StreamObserver<FileUploadStatus> responseObserver = new StreamObserver<FileUploadStatus>() {
            @Override public void onNext(FileUploadStatus v) {
                System.out.println("Server Response: " + v.getMessage() + " | Total Bytes: " + v.getSize());
            }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { latch.countDown(); }
        };

        StreamObserver<FileChunk> requestObserver = stub.uploadFile(responseObserver);

        for (int i = 1; i <= 3; i++) {
            FileChunk chunk = FileChunk.newBuilder()
                    .setSeq(i)
                    .setData(ByteString.copyFromUtf8("Chunk data part " + i))
                    .build();
            requestObserver.onNext(chunk);
            System.out.println("Sent file chunk " + i);
        }

        requestObserver.onCompleted();
        latch.await(2, TimeUnit.SECONDS);
    }

    // ----------------------------------------------------------------
    // [7] SENSOR DATA AGGREGATION STREAM
    // ----------------------------------------------------------------
    private static void uploadSensorData(ClientStreamingServiceGrpc.ClientStreamingServiceStub stub) throws InterruptedException {
        System.out.println("\n--- [7] Client Streaming: Sensor Data Aggregation ---");
        CountDownLatch latch = new CountDownLatch(1);

        StreamObserver<SensorSummary> responseObserver = new StreamObserver<SensorSummary>() {
            @Override public void onNext(SensorSummary v) {
                System.out.println("Server Calculated Average Temperature: " + v.getAverageTemperature());
            }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { latch.countDown(); }
        };

        StreamObserver<SensorReading> requestObserver = stub.sensorData(responseObserver);

        for (int i = 0; i < 5; i++) {
            requestObserver.onNext(SensorReading.newBuilder()
                    .setTemperature(20 + i)
                    .setTimestamp(System.currentTimeMillis())
                    .build());
            System.out.println("Sent sensor reading: " + (20 + i));
        }

        requestObserver.onCompleted();
        latch.await(2, TimeUnit.SECONDS);
    }

    // ----------------------------------------------------------------
    // [8] BATCH TRANSACTION STREAM
    // ----------------------------------------------------------------
    private static void batchTransactions(ClientStreamingServiceGrpc.ClientStreamingServiceStub stub) throws InterruptedException {
        System.out.println("\n--- [8] Client Streaming: Batch Transactions ---");
        CountDownLatch latch = new CountDownLatch(1);

        StreamObserver<TransactionSummary> responseObserver = new StreamObserver<TransactionSummary>() {
            @Override public void onNext(TransactionSummary v) {
                System.out.println("Transaction Summary -> Total: " + v.getTotal() + " | Sum: " + v.getSum());
            }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { latch.countDown(); }
        };

        StreamObserver<Transaction> requestObserver = stub.batchTransactions(responseObserver);

        for (int i = 1; i <= 4; i++) {
            requestObserver.onNext(Transaction.newBuilder()
                    .setId("TXN" + i)
                    .setAmount(100 + i * 10)
                    .build());
            System.out.println("Sent transaction: TXN" + i);
        }

        requestObserver.onCompleted();
        latch.await(2, TimeUnit.SECONDS);
    }

    // ----------------------------------------------------------------
    // [9] LOG UPLOAD STREAM
    // ----------------------------------------------------------------
    private static void uploadLogs(ClientStreamingServiceGrpc.ClientStreamingServiceStub stub) throws InterruptedException {
        System.out.println("\n--- [9] Client Streaming: Log Upload ---");
        CountDownLatch latch = new CountDownLatch(1);

        StreamObserver<LogIngestStatus> responseObserver = new StreamObserver<LogIngestStatus>() {
            @Override public void onNext(LogIngestStatus v) {
                System.out.println("Server: " + v.getMessage() + " | Total Entries: " + v.getEntries());
            }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { latch.countDown(); }
        };

        StreamObserver<LogEntry> requestObserver = stub.uploadLogs(responseObserver);

        for (int i = 1; i <= 3; i++) {
            requestObserver.onNext(LogEntry.newBuilder()
                    .setLevel("INFO")
                    .setMessage("Log message " + i)
                    .setTimestamp(System.currentTimeMillis())
                    .build());
            System.out.println("Sent log entry " + i);
        }

        requestObserver.onCompleted();
        latch.await(2, TimeUnit.SECONDS);
    }

    // ----------------------------------------------------------------
    // [10] VIDEO FRAME UPLOAD STREAM
    // ----------------------------------------------------------------
    private static void uploadVideoFrames(ClientStreamingServiceGrpc.ClientStreamingServiceStub stub) throws InterruptedException {
        System.out.println("\n--- [10] Client Streaming: Video Frame Upload ---");
        CountDownLatch latch = new CountDownLatch(1);

        StreamObserver<VideoUploadStatus> responseObserver = new StreamObserver<VideoUploadStatus>() {
            @Override public void onNext(VideoUploadStatus v) {
                System.out.println("Server Response: " + v.getMessage() + " | Total Frames: " + v.getFrames());
            }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { latch.countDown(); }
        };

        StreamObserver<VideoFrame> requestObserver = stub.uploadVideoFrames(responseObserver);

        for (int i = 1; i <= 5; i++) {
            requestObserver.onNext(VideoFrame.newBuilder()
                    .setFrameNumber(i)
                    .setData(ByteString.copyFromUtf8("Frame data part " + i))
                    .build());
            System.out.println("Sent video frame " + i);
        }

        requestObserver.onCompleted();
        latch.await(2, TimeUnit.SECONDS);
    }
}
