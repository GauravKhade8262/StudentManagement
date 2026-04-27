package com.example.studentmanangment.serviceImpl;

import com.example.studentmanangment.dto.AuthResponseDto;
import com.example.studentmanangment.dto.LoginRequestDto;
import com.example.studentmanangment.dto.SignupRequestDto;
import com.example.studentmanangment.entity.User;
import com.example.studentmanangment.enums.Status;
import com.example.studentmanangment.repository.UserRepository;
import com.example.studentmanangment.service.AuthService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void signup(SignupRequestDto dto) {

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());
        user.setStatus(Status.INACTIVE);

        String token = UUID.randomUUID().toString();
        user.setVerificationToken(token);

        userRepository.save(user);

        // send email (optional)
    }

    @Override
    public AuthResponseDto login(LoginRequestDto dto) {

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = "JWT_TOKEN_GENERATED_HERE"; // (use JWT later)

        AuthResponseDto response = new AuthResponseDto();
        response.setToken(token);
        response.setRole(user.getRole().name());
        response.setMessage("Login successful");

        return response;
    }

    @Override
    public String verifyUser(String token) {

        User user = userRepository.findByVerificationToken(token);

        if (user == null) {
            throw new RuntimeException("Invalid token");
        }

        user.setStatus(Status.ACTIVE);
        user.setVerificationToken(null);

        userRepository.save(user);

        return "Account verified";
    }
}