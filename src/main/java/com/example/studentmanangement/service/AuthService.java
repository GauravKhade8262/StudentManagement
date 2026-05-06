package com.example.studentmanangement.service;

import com.example.studentmanangement.dto.*;

public interface AuthService {

    void signup(SignupRequestDto dto);

    AuthResponseDto login(LoginRequestDto dto);

    String verifyUser(String token);
}