package com.example.studentmanangement.dto;

import lombok.Data;

@Data
public class FeeResponseDto {

    private String studentName;
    private String courseName;
    private double amount;
    private String status;
}