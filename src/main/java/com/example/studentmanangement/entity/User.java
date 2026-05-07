package com.example.studentmanangement.entity;

import com.example.studentmanangement.enums.Role;
import com.example.studentmanangement.enums.Status;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String email;

    @JsonIgnore  // ✅ never send password in response
    private String password;

    private String phoneNumber;
    private String address;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Enumerated(EnumType.STRING)
    private Status status;

    @JsonIgnore  // ✅ never send token in response
    private String verificationToken;
}