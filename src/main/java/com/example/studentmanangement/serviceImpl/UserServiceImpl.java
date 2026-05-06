package com.example.studentmanangement.serviceImpl;

import com.example.studentmanangement.entity.User;
import com.example.studentmanangement.enums.Role;
import com.example.studentmanangement.repository.UserRepository;
import com.example.studentmanangement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service   // 🔥 VERY IMPORTANT
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public Object getAllUsers() {
        return null;
    }

    @Override
    public void deleteUser(int userId) {

    }

    // 🧾 SIGNUP
    @Override
    public User registerUser(User user) {

        // check email already exists
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser.isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        // default role
        if (user.getRole() == null) {
            user.setRole(Role.STUDENT);
        }

        // generate verification token (optional)
        user.setVerificationToken(UUID.randomUUID().toString());

        return userRepository.save(user);
    }

    // 🔐 LOGIN
    @Override
    public User login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }

    // 👤 GET PROFILE
    @Override
    public User getUserById(int id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ✏️ UPDATE PROFILE
    @Override
    public User updateUser(int id, User updatedUser) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(updatedUser.getName());
        user.setPhoneNumber(updatedUser.getPhoneNumber());
        user.setAddress(updatedUser.getAddress());

        return userRepository.save(user);
    }

}