package com.example.studentmanangement.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String courseName;

    private String description;

    private double fees;

    private String duration; // example: "3 months"

    // 🔗 Many students can enroll in many courses


    @ManyToMany(mappedBy = "courses")
    @JsonIgnore   // 🔥 ADD THIS
    private List<Student> students;

}