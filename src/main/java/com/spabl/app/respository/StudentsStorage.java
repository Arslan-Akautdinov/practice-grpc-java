package com.spabl.app.respository;

import com.spabl.app.students.Messages;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class StudentsStorage {
    Map<Integer, Messages.Student> students = new HashMap<>();

    public Messages.Student save(Messages.Student student) {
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
        var studentWithId = student.toBuilder().setId(nextId).build();
        students.put(nextId, studentWithId);
        return studentWithId;
    }

    public boolean containsKey(int id) {
        return students.containsKey(id);
    }

    public Messages.Student get(int id) {
        return students.get(id);
    }
}
