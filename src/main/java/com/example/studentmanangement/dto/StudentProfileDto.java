package com.example.studentmanangement.dto;

import com.example.studentmanangement.enums.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class StudentProfileDto {

    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String address;

    private String education;
    private int age;

    private Gender gender;

    private LocalDate dateOfBirth;

    private String aadhaarNumber;
}