package com.grpc.server;

import io.grpc.Server;
import io.grpc.ServerBuilder;

public class ServerMain {
    public static void main(String[] args) throws Exception {
        Server server = ServerBuilder.forPort(50051)
                .addService(new ServerStreamingServiceImpl())
                .addService(new ClientStreamingServiceImpl())
                .addService(new BidiStreamingServiceImpl())
                .build();

        server.start();
        System.out.println("🚀 gRPC Server started on port 50051");
        server.awaitTermination();
    }
}
