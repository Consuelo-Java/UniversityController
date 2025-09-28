package com.exercise.university.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class Course {

    @Id
    private Long id;

    @NotBlank(message = "Il nome e' obbligatorio")
    private String name;

    private String description;

    private List<Student> students;

    public Course(String name, String description, List<Student> students) {
        this.name = name;
        this.description = description;
        this.students = students;
    }

    public Course(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Course(String name) {
        this.name = name;
    }

    public Course() {
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
