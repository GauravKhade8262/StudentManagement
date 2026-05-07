package com.example.studentmanangement.serviceImpl;

import com.example.studentmanangement.config.JwtUtil;
import com.example.studentmanangement.dto.AuthResponseDto;
import com.example.studentmanangement.dto.LoginRequestDto;
import com.example.studentmanangement.dto.SignupRequestDto;
import com.example.studentmanangement.entity.User;
import com.example.studentmanangement.enums.Status;
import com.example.studentmanangement.repository.UserRepository;
import com.example.studentmanangement.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void signup(SignupRequestDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword())); // ✅ BCrypt hash
        user.setRole(dto.getRole());
        user.setStatus(Status.INACTIVE);
        user.setVerificationToken(UUID.randomUUID().toString());

        userRepository.save(user); // ✅ actually saves to DB
    }

    @Override
    public AuthResponseDto login(LoginRequestDto dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        AuthResponseDto response = new AuthResponseDto();
        response.setToken(token);
        response.setRole(user.getRole().name());
        response.setMessage("Login successful");

        return response;
    }

    @Override
    public String verifyUser(String token) {
        User user = userRepository.findByVerificationToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid token"));

        user.setStatus(Status.ACTIVE);
        user.setVerificationToken(null);
        userRepository.save(user);

        return "User verified successfully";
    }
}