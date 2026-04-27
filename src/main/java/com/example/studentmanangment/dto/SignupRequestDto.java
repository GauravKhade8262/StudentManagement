package com.example.studentmanangment.dto;

import com.example.studentmanangment.enums.Role;
import lombok.Data;

@Data
public class SignupRequestDto {

    private String name;
    private String email;
    private String password;
    private Role role;
}