package com.exercise.university.services;

import com.exercise.university.entities.Student;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StudentService {
    private Map<Long, Student> students = new HashMap<>();
    private Long nextId = 1L;

    public Student createStudent(Student student) {
        student.setId(nextId++);
        students.put(student.getId(), student);
        return student;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    public Student getStudentById(Long id) {
        return students.get(id);
    }
}
