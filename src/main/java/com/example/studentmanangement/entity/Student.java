package com.example.studentmanangement.entity;

import com.example.studentmanangement.enums.Gender;
import com.example.studentmanangement.enums.Status;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String address;
    private String education;
    private int age;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private LocalDate dateOfBirth;
    private String profilePicture;

    @Column(unique = true, length = 12)
    private String aadhaarNumber;

    @Enumerated(EnumType.STRING)
    private Status status;

    // 🔗 USER CONNECTION (VERY IMPORTANT)
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // 📚 COURSE RELATION
    @ManyToMany
    @JoinTable(
            name = "enrollment",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses;
}