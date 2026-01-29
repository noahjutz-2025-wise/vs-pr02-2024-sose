package org.example.ue4_1;

import io.grpc.ServerBuilder;
import java.io.IOException;

public class Server {
  static void main() throws IOException, InterruptedException {
    final var server = ServerBuilder.forPort(8080).addService(new MyService()).build();
    server.start();
    server.awaitTermination();
  }
}
