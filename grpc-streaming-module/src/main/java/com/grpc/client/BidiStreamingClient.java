package com.grpc.client;

import com.grpc.streamingdemo.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import com.google.protobuf.ByteString;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class BidiStreamingClient {

    public static void main(String[] args) throws InterruptedException {
        // 1️⃣ Create channel and stub
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 50051)
                .usePlaintext()
                .build();

        BidiStreamingServiceGrpc.BidiStreamingServiceStub stub =
                BidiStreamingServiceGrpc.newStub(channel);

        System.out.println("==============================================");
        System.out.println("        🔵 BIDIRECTIONAL STREAMING CLIENT      ");
        System.out.println("==============================================");

        // Run all 5 bidirectional streaming scenarios
        chatScenario(stub);
        gameStreamScenario(stub);
        tradeStreamScenario(stub);
        liveInferenceScenario(stub);
        collaborativeEditsScenario(stub);

        System.out.println("\n✅ All 5 Bidirectional Streaming scenarios completed successfully!");
        channel.shutdownNow();
    }

    // ----------------------------------------------------------------
    // [11] CHAT APPLICATION STREAM
    // ----------------------------------------------------------------
    private static void chatScenario(BidiStreamingServiceGrpc.BidiStreamingServiceStub stub) throws InterruptedException {
        System.out.println("\n--- [11] Bidi Streaming: Chat Application ---");
        CountDownLatch latch = new CountDownLatch(1);

        StreamObserver<ChatMessage> requestObserver = stub.chat(new StreamObserver<ChatMessage>() {
            @Override public void onNext(ChatMessage v) { System.out.println("Server: " + v.getMessage()); }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { System.out.println("Chat completed."); latch.countDown(); }
        });

        requestObserver.onNext(ChatMessage.newBuilder().setSender("Rasheed").setMessage("Hello Server!").build());
        requestObserver.onNext(ChatMessage.newBuilder().setSender("Rasheed").setMessage("How are you?").build());
        requestObserver.onNext(ChatMessage.newBuilder().setSender("Rasheed").setMessage("This is a streaming test.").build());
        requestObserver.onCompleted();

        latch.await(3, TimeUnit.SECONDS);
    }

    // ----------------------------------------------------------------
    // [12] GAME ACTION STREAM
    // ----------------------------------------------------------------
    private static void gameStreamScenario(BidiStreamingServiceGrpc.BidiStreamingServiceStub stub) throws InterruptedException {
        System.out.println("\n--- [12] Bidi Streaming: Game Action Stream ---");
        CountDownLatch latch = new CountDownLatch(1);

        StreamObserver<GameAction> requestObserver = stub.gameStream(new StreamObserver<GameState>() {
            @Override public void onNext(GameState v) { System.out.println("Server Game Update: " + v.getState()); }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { System.out.println("Game stream ended."); latch.countDown(); }
        });

        for (int i = 1; i <= 3; i++) {
            requestObserver.onNext(GameAction.newBuilder()
                    .setPlayerId("P1")
                    .setAction("Move-" + i)
                    .setSeq(i)
                    .build());
            System.out.println("Sent Player Action: Move-" + i);
        }

        requestObserver.onCompleted();
        latch.await(3, TimeUnit.SECONDS);
    }

    // ----------------------------------------------------------------
    // [13] TRADE STREAM (REAL-TIME ORDER ACKS)
    // ----------------------------------------------------------------
    private static void tradeStreamScenario(BidiStreamingServiceGrpc.BidiStreamingServiceStub stub) throws InterruptedException {
        System.out.println("\n--- [13] Bidi Streaming: Trade Orders ---");
        CountDownLatch latch = new CountDownLatch(1);

        StreamObserver<TradeOrder> requestObserver = stub.tradeStream(new StreamObserver<TradeAck>() {
            @Override public void onNext(TradeAck v) {
                System.out.println("Server Ack: Order " + v.getOrderId() + " -> " + v.getStatus());
            }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { System.out.println("Trade stream completed."); latch.countDown(); }
        });

        for (int i = 1; i <= 3; i++) {
            requestObserver.onNext(TradeOrder.newBuilder()
                    .setOrderId("ORD-" + i)
                    .setSymbol("AAPL")
                    .setQty(100)
                    .setPrice(150 + i)
                    .build());
            System.out.println("Sent trade order ORD-" + i);
        }

        requestObserver.onCompleted();
        latch.await(3, TimeUnit.SECONDS);
    }

    // ----------------------------------------------------------------
    // [14] LIVE AI INFERENCE STREAM
    // ----------------------------------------------------------------
    private static void liveInferenceScenario(BidiStreamingServiceGrpc.BidiStreamingServiceStub stub) throws InterruptedException {
        System.out.println("\n--- [14] Bidi Streaming: Live AI Inference ---");
        CountDownLatch latch = new CountDownLatch(1);

        StreamObserver<AudioFrame> requestObserver = stub.liveInference(new StreamObserver<Transcription>() {
            @Override public void onNext(Transcription v) {
                System.out.println("Server Partial/Final Transcription: " + v.getText());
            }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { System.out.println("Inference completed."); latch.countDown(); }
        });

        for (int i = 1; i <= 3; i++) {
            requestObserver.onNext(AudioFrame.newBuilder()
                    .setSeq(i)
                    .setData(ByteString.copyFromUtf8("Audio data chunk " + i))
                    .build());
            System.out.println("Sent audio chunk " + i);
        }

        requestObserver.onCompleted();
        latch.await(3, TimeUnit.SECONDS);
    }

    // ----------------------------------------------------------------
    // [15] COLLABORATIVE EDITING STREAM
    // ----------------------------------------------------------------
    private static void collaborativeEditsScenario(BidiStreamingServiceGrpc.BidiStreamingServiceStub stub) throws InterruptedException {
        System.out.println("\n--- [15] Bidi Streaming: Collaborative Document Edits ---");
        CountDownLatch latch = new CountDownLatch(1);

        StreamObserver<EditOperation> requestObserver = stub.collaborativeEdits(new StreamObserver<EditOperation>() {
            @Override public void onNext(EditOperation v) {
                System.out.println("Server Broadcast -> " + v.getUserId() + ": " + v.getChange());
            }
            @Override public void onError(Throwable t) { t.printStackTrace(); }
            @Override public void onCompleted() { System.out.println("Collaboration session closed."); latch.countDown(); }
        });

        for (int i = 1; i <= 3; i++) {
            requestObserver.onNext(EditOperation.newBuilder()
                    .setUserId("User" + i)
                    .setChange("Edited line " + i)
                    .setTimestamp(System.currentTimeMillis())
                    .build());
            System.out.println("Sent edit from User" + i);
        }

        requestObserver.onCompleted();
        latch.await(3, TimeUnit.SECONDS);
    }
}
