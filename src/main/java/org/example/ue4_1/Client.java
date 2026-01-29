package org.example.ue4_1;

import com.google.protobuf.Empty;
import com.noahjutz.proto.MyEnum;
import com.noahjutz.proto.MyEnumMsg;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;

public class Client {
  private static final com.noahjutz.proto.MyMsg m =
      com.noahjutz.proto.MyMsg.newBuilder()
          .setX("")
          .addAllY(List.of(Empty.newBuilder().build(), Empty.newBuilder().build()))
          .setZ(MyEnum.DUMB)
          .build();

  static void main() throws InterruptedException {
    final var stub =
        com.noahjutz.proto.MyServiceGrpc.newStub(
            ManagedChannelBuilder.forAddress("localhost", 8080).usePlaintext().build());

    AtomicReference<StreamObserver<com.noahjutz.proto.MyMsg>> requestObserverRef =
        new AtomicReference<>();
    final var handle =
        stub.myRpc(
            new StreamObserver<MyEnumMsg>() {
              @Override
              public void onNext(MyEnumMsg myEnumMsg) {
                // stub.myRpc();
                var x = requestObserverRef.get();
                if (x != null) {
                  x.onNext(m);
                }
              }

              @Override
              public void onError(Throwable throwable) {}

              @Override
              public void onCompleted() {}
            });

    requestObserverRef.set(handle);

    handle.onNext(com.noahjutz.proto.MyMsg.getDefaultInstance());

    Thread.sleep(100000);
  }
}
