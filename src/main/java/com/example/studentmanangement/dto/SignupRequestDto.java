package com.example.studentmanangement.dto;

import com.example.studentmanangement.enums.Role;
import lombok.Data;

@Data
public class SignupRequestDto {

    private String name;
    private String email;
    private String password;
    private Role role;
}