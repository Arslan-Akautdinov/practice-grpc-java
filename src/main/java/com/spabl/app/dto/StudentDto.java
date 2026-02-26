package com.spabl.app.dto;

import java.util.List;

public record StudentDto(
        int id,
        int age,
        String name,
        List<Integer>  scores,
        List<SubjectDto> subjects
) { }
