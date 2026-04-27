package com.example.studentmanangment.dto;

import lombok.Data;

@Data
public class FeeDto {

    private int courseId;
    private double amount;
    private String paymentMethod;
}