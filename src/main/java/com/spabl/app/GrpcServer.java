package com.spabl.app;

import io.grpc.ServerBuilder;

import java.io.IOException;

public class GrpcServer {
    public static void start() throws IOException {
        var studentService  = new StudentService();
        var server = ServerBuilder
                .forPort(9090)
                .addService(studentService)
                .build();
        server.start();
    }
}

// Server
// Service