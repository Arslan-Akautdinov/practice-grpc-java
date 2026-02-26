package com.spabl.app.controller;

import com.spabl.app.dto.StudentDto;
import com.spabl.app.respository.StudentsStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import static com.spabl.app.mapper.StudentMapper.mapStudentsDto;

@RestController
@RequestMapping("student")
public class StudentController {

    private final StudentsStorage studentsStorage;

    @Autowired
    public StudentController(StudentsStorage studentsStorage) {
        this.studentsStorage = studentsStorage;
    }

    @GetMapping("/{id}")
    public StudentDto getStudents(@PathVariable int id) {
        return mapStudentsDto(studentsStorage.get(id));
    }
}
