package com.example.demo.models.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Course {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Teacher teacher;

    private String title;
    private Integer credits;

    @ManyToMany(mappedBy = "courses")
    private List<Student> students = new ArrayList<>();
}


