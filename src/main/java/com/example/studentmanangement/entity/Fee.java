package com.example.studentmanangement.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Fee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // 🔗 Student
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    // 🔗 Course
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    private double amount;

    private LocalDate paymentDate;

    private String paymentMethod; // UPI, CARD, CASH

    private String status; // PAID, PENDING
}