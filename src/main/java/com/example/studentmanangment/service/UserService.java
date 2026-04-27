package com.example.studentmanangment.service;

import com.example.studentmanangment.entity.User;

public interface UserService {

    Object getAllUsers();

    void deleteUser(int userId);

    // 🧾 SIGNUP
    User registerUser(User user);

    // 🔐 LOGIN
    User login(String email, String password);

    // 👤 GET PROFILE
    User getUserById(int id);

    // ✏️ UPDATE PROFILE
    User updateUser(int id, User updatedUser);
}