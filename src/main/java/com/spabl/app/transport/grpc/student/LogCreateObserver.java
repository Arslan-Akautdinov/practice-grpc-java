package com.spabl.app.transport.grpc.student;

import com.spabl.app.students.Messages;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.stub.StreamObserver;

public class LogCreateObserver {

    public static final StreamObserver observer = new StreamObserver<Messages.Student>() {
        @Override
        public void onNext(Messages.Student student) {
            System.out.println("Receive student " + student.toString());
        }

        @Override
        public void onError(Throwable throwable) {
            if (throwable instanceof StatusRuntimeException ex) {
                if (ex.getStatus() == Status.NOT_FOUND) {
                    System.out.println("Not found");
                    return;
                } else {
                    System.out.println("Receive error" + ex.getMessage());
                    return;
                }
                //...
            }
        }

        @Override
        public void onCompleted() {
            System.out.println("on complete for crete create observer");
        }
    };
}
