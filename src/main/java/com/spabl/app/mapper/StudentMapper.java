package com.spabl.app.mapper;

import com.spabl.app.dto.StudentDto;
import com.spabl.app.dto.SubjectDto;
import com.spabl.app.students.Messages;

public class StudentMapper {
    public static StudentDto mapStudentsDto(Messages.Student student) {
        return new StudentDto(
                student.getId(),
                student.getAge(),
                student.getName(),
                student.getScoresList(),
                student.getSubjectsList().stream().map(StudentMapper::map).toList()
        );
    }

    public static SubjectDto map(Messages.Subject subject) {
        return new SubjectDto(subject.getName());
    }
}
