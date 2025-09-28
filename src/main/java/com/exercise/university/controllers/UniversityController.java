package com.exercise.university.controllers;

import com.exercise.university.entities.Student;
import com.exercise.university.services.CourseService;
import com.exercise.university.services.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/university")
public class UniversityController {
    private final CourseService courseService;
    private final StudentService studentService;

    public UniversityController(CourseService courseService, StudentService studentService) {
        this.courseService = courseService;
        this.studentService = studentService;
    }

    @PostMapping("/enroll")
    public ResponseEntity<String> enrollStudent(@RequestParam Long courseId, @RequestParam Long studentId) {
        Student student = studentService.getStudentById(studentId);
        if (student == null) return ResponseEntity.badRequest().body("Studente inesistente");
        boolean success = courseService.enrollStudent(courseId, student);
        return success ? ResponseEntity.ok("Studente iscritto") : ResponseEntity.badRequest().body("Errore iscrizione");
    }

    @GetMapping("/course/{courseId}/students")
    public List<Student> getStudentsInCourse(@PathVariable Long courseId) {
        return courseService.getStudentsInCourse(courseId);
    }

    @DeleteMapping("/remove")
    public ResponseEntity<String> removeStudent(@RequestParam Long courseId, @RequestParam Long studentId) {
        boolean success = courseService.removeStudent(courseId, studentId);
        return success ? ResponseEntity.ok("Studente rimosso") : ResponseEntity.badRequest().body("Errore rimozione");
    }
}
