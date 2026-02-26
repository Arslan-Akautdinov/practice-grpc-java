package com.spabl.app.transport.grpc.student;

import com.spabl.app.respository.StudentsStorage;
import com.spabl.app.students.Messages;
import com.spabl.app.students.StudentServiceGrpc;
import com.spabl.app.students.StudentServiceOuterClass;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class StudentService extends StudentServiceGrpc.StudentServiceImplBase {

    private final StudentsStorage studentsStorage;

    @Autowired
    public StudentService(StudentsStorage studentsStorage) {
        this.studentsStorage = studentsStorage;
    }

    @Override
    public void create(
            Messages.Student request,
            StreamObserver<Messages.Student> responseObserver
    ) {
        responseObserver.onNext(studentsStorage.save(request));
        responseObserver.onCompleted();
    }

    @Override
    public void select(
            StudentServiceOuterClass.StudentId request,
            StreamObserver<Messages.Student> responseObserver
    ) {
        var studentId = request.getStudentId();

        if (!studentsStorage.containsKey(studentId)) {
            var ex = Status
                    .NOT_FOUND
                    .withDescription("Student not found by id " + studentId)
                    .asException();
            responseObserver.onError(ex);
            return;
        }

        var student = studentsStorage.get(request.getStudentId());
        responseObserver.onNext(student);
        responseObserver.onCompleted();
    }
}
