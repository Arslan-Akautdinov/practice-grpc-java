package com.spabl.app;

import com.spabl.app.students.Messages;
import com.spabl.app.students.StudentServiceOuterClass;
import com.spabl.app.transport.grpc.student.LogCreateObserver;
import com.spabl.app.transport.grpc.student.StudentServiceGrpcClient;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.stub.StreamObserver;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class GeneratorService {

    public void generate() throws InterruptedException {
        StudentServiceGrpcClient client = new StudentServiceGrpcClient();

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

        client.getStub().create(student, LogCreateObserver.observer);

        Thread.sleep(1000);

        CompletableFuture.runAsync(() -> {
            // ...
        });

        var request = StudentServiceOuterClass.StudentId
                .newBuilder()
                .setStudentId(1)
                .build();

        // ....

        // student
        client.getStub().select(request, new StreamObserver<>() {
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
