package com.exercise.university.services;

import com.exercise.university.entities.Course;
import com.exercise.university.entities.Student;
import org.springframework.stereotype.Service;
import java.util.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CourseService {
    private Map<Long, Course> courses = new HashMap<>();
    private Long nextId = 1L;

    public Course createCourse(Course course) {
        course.setId(nextId++);
        courses.put(course.getId(), course);
        return course;
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses.values());
    }

    public Course getCourseById(Long id) {
        return courses.get(id);
    }

    public boolean enrollStudent(Long courseId, Student student) {
        Course course = courses.get(courseId);
        if(course.getStudents() == null){
            course.setStudents(new ArrayList<Student>());
        }
        if (course == null || course.getStudents().contains(student)) return false;
        course.getStudents().add(student);
        return true;
    }

    public boolean removeStudent(Long courseId, Long studentId) {
        Course course = courses.get(courseId);
        if (course == null) return false;
        return course.getStudents().removeIf(s -> s.getId().equals(studentId));
    }

    public List<Student> getStudentsInCourse(Long courseId) {
        Course course = courses.get(courseId);
        return course != null ? course.getStudents() : Collections.emptyList();
    }
}