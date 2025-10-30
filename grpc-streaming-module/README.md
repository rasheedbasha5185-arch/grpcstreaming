# grpc-streaming-module
This module contains 15 streaming scenarios (5 server-streaming, 5 client-streaming, 5 bidi-streaming).
Build with:
  mvn -f grpc-streaming-module clean compile
Run server:
  mvn -f grpc-streaming-module exec:java -Dexec.mainClass="com.grpc.server.ServerMain"
Run client:
  mvn -f grpc-streaming-module exec:java -Dexec.mainClass="com.grpc.client.ClientExamples"
