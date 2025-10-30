package com.grpc.server;

import com.grpc.streamingdemo.*;
import io.grpc.stub.StreamObserver;
import com.google.protobuf.ByteString;

public class ClientStreamingServiceImpl extends ClientStreamingServiceGrpc.ClientStreamingServiceImplBase {

    @Override
    public StreamObserver<FileChunk> uploadFile(StreamObserver<FileUploadStatus> responseObserver) {
        return new StreamObserver<FileChunk>() {
            int totalSize = 0;

            @Override
            public void onNext(FileChunk chunk) {
                totalSize += chunk.getData().size();
                System.out.println("Received File Chunk #" + chunk.getSeq());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Upload File Error: " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                FileUploadStatus status = FileUploadStatus.newBuilder()
                        .setMessage("File uploaded successfully")
                        .setSize(totalSize)
                        .build();
                responseObserver.onNext(status);
                responseObserver.onCompleted();
            }
        };
    }

    @Override
    public StreamObserver<SensorReading> sensorData(StreamObserver<SensorSummary> responseObserver) {
        return new StreamObserver<SensorReading>() {
            double totalTemp = 0;
            int count = 0;

            @Override
            public void onNext(SensorReading reading) {
                totalTemp += reading.getTemperature();
                count++;
                System.out.println("Received temperature: " + reading.getTemperature());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Sensor Data Error: " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                double avg = count == 0 ? 0 : totalTemp / count;
                responseObserver.onNext(SensorSummary.newBuilder()
                        .setAverageTemperature(avg)
                        .build());
                responseObserver.onCompleted();
            }
        };
    }

    @Override
    public StreamObserver<Transaction> batchTransactions(StreamObserver<TransactionSummary> responseObserver) {
        return new StreamObserver<Transaction>() {
            int count = 0;
            double sum = 0;

            @Override
            public void onNext(Transaction txn) {
                count++;
                sum += txn.getAmount();
                System.out.println("Received Transaction: " + txn.getId());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Transaction Error: " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                responseObserver.onNext(TransactionSummary.newBuilder()
                        .setTotal(count)
                        .setSum(sum)
                        .build());
                responseObserver.onCompleted();
            }
        };
    }

    @Override
    public StreamObserver<LogEntry> uploadLogs(StreamObserver<LogIngestStatus> responseObserver) {
        return new StreamObserver<LogEntry>() {
            int count = 0;

            @Override
            public void onNext(LogEntry entry) {
                count++;
                System.out.println("Received Log: " + entry.getMessage());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Log Upload Error: " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                responseObserver.onNext(LogIngestStatus.newBuilder()
                        .setMessage("Logs ingested successfully")
                        .setEntries(count)
                        .build());
                responseObserver.onCompleted();
            }
        };
    }

    @Override
    public StreamObserver<VideoFrame> uploadVideoFrames(StreamObserver<VideoUploadStatus> responseObserver) {
        return new StreamObserver<VideoFrame>() {
            int frames = 0;

            @Override
            public void onNext(VideoFrame frame) {
                frames++;
                System.out.println("Received video frame #" + frame.getFrameNumber());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Video Upload Error: " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                responseObserver.onNext(VideoUploadStatus.newBuilder()
                        .setMessage("Frames received successfully")
                        .setFrames(frames)
                        .build());
                responseObserver.onCompleted();
            }
        };
    }
}
