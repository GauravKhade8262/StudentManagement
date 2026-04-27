package com.example.studentmanangment.dto;

import lombok.Data;

@Data
public class AuthResponseDto {

    private String token;
    private String role;
    private String message;
}