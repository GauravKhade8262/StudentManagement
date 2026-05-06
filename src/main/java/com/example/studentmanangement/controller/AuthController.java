package com.example.studentmanangement.controller;

import com.example.studentmanangement.dto.AuthResponseDto;
import com.example.studentmanangement.dto.LoginRequestDto;
import com.example.studentmanangement.dto.SignupRequestDto;
import com.example.studentmanangement.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public String signup(@RequestBody SignupRequestDto dto) {
        authService.signup(dto);
        return "User registered successfully";
    }

    @PostMapping("/login")
    public AuthResponseDto login(@RequestBody LoginRequestDto dto) {
        return authService.login(dto);
    }

    @GetMapping("/verify")
    public String verify(@RequestParam String token) {
        return authService.verifyUser(token);
    }
}