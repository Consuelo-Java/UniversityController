package com.exercise.university.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

public class Student {

    @Id
    private Long id;

    @NotBlank(message = "Il nome e' obbligatorio")
    private String name;

    @NotBlank(message = "L'eta' e' obbligatoria")
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

}
