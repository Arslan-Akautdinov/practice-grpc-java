package com.spabl.app.transport.grpc;

import com.spabl.app.GeneratorService;
import com.spabl.app.transport.grpc.student.StudentService;
import io.grpc.ServerBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.IOException;

@Service
public class GrpcServer {

    private final StudentService studentService;
    private final GeneratorService generatorService;

    @Autowired
    public GrpcServer(StudentService studentService, GeneratorService generatorService) throws IOException, InterruptedException {
        this.studentService = studentService;
        this.generatorService = generatorService;
        start();
    }

    public void start() throws IOException, InterruptedException {
        System.out.println("Grpc server started");
        var server = ServerBuilder
                .forPort(9090)
                .addService(studentService)
                .build();
        server.start();
        generatorService.generate();
    }
}
