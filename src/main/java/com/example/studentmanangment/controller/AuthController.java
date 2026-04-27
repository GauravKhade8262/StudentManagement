package com.example.studentmanangment.controller;

import com.example.studentmanangment.dto.AuthResponseDto;
import com.example.studentmanangment.dto.LoginRequestDto;
import com.example.studentmanangment.dto.SignupRequestDto;
import com.example.studentmanangment.service.AuthService;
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