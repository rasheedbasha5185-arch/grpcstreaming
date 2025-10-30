package com.grpc.server;

import com.grpc.streamingdemo.*;
import io.grpc.stub.StreamObserver;
import com.google.protobuf.ByteString;

import java.util.Random;

public class BidiStreamingServiceImpl extends BidiStreamingServiceGrpc.BidiStreamingServiceImplBase {

    @Override
    public StreamObserver<ChatMessage> chat(StreamObserver<ChatMessage> responseObserver) {
        return new StreamObserver<ChatMessage>() {
            @Override
            public void onNext(ChatMessage msg) {
                System.out.println("Client Chat: " + msg.getSender() + " -> " + msg.getMessage());
                responseObserver.onNext(ChatMessage.newBuilder()
                        .setSender("Server")
                        .setMessage("Ack: " + msg.getMessage())
                        .build());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Chat Error: " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                responseObserver.onCompleted();
            }
        };
    }

    @Override
    public StreamObserver<GameAction> gameStream(StreamObserver<GameState> responseObserver) {
        return new StreamObserver<GameAction>() {
            @Override
            public void onNext(GameAction action) {
                System.out.println("Game Action: " + action.getPlayerId() + " -> " + action.getAction());
                responseObserver.onNext(GameState.newBuilder()
                        .setState("Updated after " + action.getAction())
                        .build());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Game Stream Error: " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                responseObserver.onCompleted();
            }
        };
    }

    @Override
    public StreamObserver<TradeOrder> tradeStream(StreamObserver<TradeAck> responseObserver) {
        return new StreamObserver<TradeOrder>() {
            @Override
            public void onNext(TradeOrder order) {
                System.out.println("Trade Order Received: " + order.getOrderId());
                responseObserver.onNext(TradeAck.newBuilder()
                        .setOrderId(order.getOrderId())
                        .setStatus("ACCEPTED")
                        .build());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Trade Stream Error: " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                responseObserver.onCompleted();
            }
        };
    }

    @Override
    public StreamObserver<AudioFrame> liveInference(StreamObserver<Transcription> responseObserver) {
        return new StreamObserver<AudioFrame>() {
            @Override
            public void onNext(AudioFrame frame) {
                System.out.println("Audio frame received: " + frame.getSeq());
                responseObserver.onNext(Transcription.newBuilder()
                        .setText("Partial transcription for frame " + frame.getSeq())
                        .build());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Live Inference Error: " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                responseObserver.onNext(Transcription.newBuilder().setText("Final transcription complete").build());
                responseObserver.onCompleted();
            }
        };
    }

    @Override
    public StreamObserver<EditOperation> collaborativeEdits(StreamObserver<EditOperation> responseObserver) {
        return new StreamObserver<EditOperation>() {
            @Override
            public void onNext(EditOperation op) {
                System.out.println("Edit received from " + op.getUserId() + ": " + op.getChange());
                responseObserver.onNext(op);
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Edit Stream Error: " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                responseObserver.onCompleted();
            }
        };
    }
}
