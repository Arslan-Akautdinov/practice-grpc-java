package com.spabl.app;

import com.spabl.app.students.Messages;
import com.spabl.app.students.StudentServiceGrpc;
import com.spabl.app.students.StudentServiceOuterClass;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;

import java.util.HashMap;
import java.util.Map;

public class StudentService extends StudentServiceGrpc.StudentServiceImplBase {

    Map<Integer, Messages.Student> students = new HashMap<>();

    @Override
    public void create(
            Messages.Student request,
            StreamObserver<Messages.Student> responseObserver
    ) {
        final int nextId;
        if (students.isEmpty()) {
            nextId = 1;
        } else {
            nextId = students
                    .keySet()
                    .stream()
                    .mapToInt(k -> k)
                    .max()
                    .getAsInt() + 1;
        }

        var studentWithId = request.toBuilder().setId(nextId).build();

        students.put(nextId, studentWithId);

        responseObserver.onNext(studentWithId);
        responseObserver.onCompleted();
    }

    @Override
    public void select(
            StudentServiceOuterClass.StudentId request,
            StreamObserver<Messages.Student> responseObserver
    ) {
        var studentId = request.getStudentId();

        if (!students.containsKey(studentId)) {
            var ex = Status
                    .NOT_FOUND
                    .withDescription("Student not found by id " + studentId)
                    .asException();
            responseObserver.onError(ex);
            return;
        }

        var student = students.get(request.getStudentId());
        responseObserver.onNext(student);
        responseObserver.onCompleted();
    }
}
