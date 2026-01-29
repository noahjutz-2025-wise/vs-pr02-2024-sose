package org.example.ue4_1;

import com.noahjutz.proto.MyEnum;
import com.noahjutz.proto.MyEnumMsg;
import com.noahjutz.proto.MyMsg;
import io.grpc.stub.StreamObserver;

public class MyService extends com.noahjutz.proto.MyServiceGrpc.MyServiceImplBase {
    @Override
    public StreamObserver<MyMsg> myRpc(StreamObserver<MyEnumMsg> o) {
    return new StreamObserver<MyMsg>() {
      @Override
      public void onNext(MyMsg m) {
        m.getX();
        System.out.println(m);
        o.onNext(MyEnumMsg.newBuilder().setE(MyEnum.DUMB).build());
      }

      @Override
      public void onError(Throwable throwable) {}

      @Override
      public void onCompleted() {}
    };
    }
}
