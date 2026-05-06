package com.example.studentmanangement.service;

import com.example.studentmanangement.entity.User;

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