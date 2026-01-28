package org.example.ue3_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class Server {
  private static final Executor e = Executors.newFixedThreadPool(8);

  static void main() {
    try (final var s = new ServerSocket(8080)) {
      while (true) {
        final var c = s.accept();
        e.execute(
            () -> {
              try (
                  final var w = new PrintWriter(c.getOutputStream());
                  final var r = new BufferedReader(new InputStreamReader(c.getInputStream()))) {
                final var l = r.readLine();
                System.out.println(l);
                w.println(l);
                w.flush();
              } catch (IOException ex) {
                ex.printStackTrace();
              }
            });
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
