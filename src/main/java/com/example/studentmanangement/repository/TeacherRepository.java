package com.example.studentmanangement.repository;

import com.example.studentmanangement.entity.Teacher;
import com.example.studentmanangement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
    Optional<Teacher> findByUserId(int userId); // ✅ add this
}