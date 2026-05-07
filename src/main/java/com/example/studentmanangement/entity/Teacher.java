package com.example.studentmanangement.entity;

import com.example.studentmanangement.enums.Gender;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;  // ✅ changed from String to int

    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String address;
    private String education;
    private int age;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private int experience;
    private String profilePicture;

    @Column(unique = true, length = 12)
    private String aadhaarNumber;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}