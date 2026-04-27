package com.example.studentmanangment.service;

import com.example.studentmanangment.dto.*;

public interface AuthService {

    void signup(SignupRequestDto dto);

    AuthResponseDto login(LoginRequestDto dto);

    String verifyUser(String token);
}