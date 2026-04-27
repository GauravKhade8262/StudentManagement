package com.example.studentmanangment.entity;

import com.example.studentmanangment.enums.Role;
import com.example.studentmanangment.enums.Status;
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
    private String password;
    private String phoneNumber;
    private String address;

    private Role role;

    private String verificationToken;

    public void setStatus(Status status) {
    }
}