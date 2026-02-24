package com.spabl.app;

import com.spabl.app.students.Messages;
import com.spabl.app.students.StudentServiceGrpc;
import com.spabl.app.students.StudentServiceOuterClass;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.stub.StreamObserver;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws InterruptedException, IOException {

        GrpcServer.start();

        var channel = ManagedChannelBuilder
                .forAddress("localhost", 9090)
                .usePlaintext()
                .build();

        var stub = StudentServiceGrpc.newStub(channel);

        var sub1 = Messages.Subject
                .newBuilder()
                .setName("Math")
                .build();

        var sub2 = Messages
                .Subject
                .newBuilder()
                .setName("His")
                .build();

        var student = Messages.Student
                .newBuilder()
                .setAge(10)
                .setName("Name")
                .addSubjects(sub1)
                .addSubjects(sub2)
                .addScores(5)
                .addScores(2)
                .addScores(5)
                .build();

        stub.create(student, LogCreateObserver.observer);

        Thread.sleep(1000);

        var request = StudentServiceOuterClass.StudentId
                .newBuilder()
                .setStudentId(1)
                .build();

        stub.select(request, new StreamObserver<>() {
            @Override
            public void onNext(Messages.Student student) {
                System.out.println("Receive student selected " + student);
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

            }
        });

        Thread.sleep(2000);
    }
}