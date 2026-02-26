package com.spabl.app.transport.grpc.student;

import com.spabl.app.students.StudentServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class StudentServiceGrpcClient {

    // Канал для клиента
    private final ManagedChannel channel = ManagedChannelBuilder
            .forAddress("localhost", 9090)
            .usePlaintext()
            .build();

    // Клиент
    private StudentServiceGrpc.StudentServiceStub stub = StudentServiceGrpc.newStub(channel);

    public StudentServiceGrpc.StudentServiceStub getStub() {
        return stub;
    }
}
