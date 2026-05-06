package com.example.studentmanangement.repository;

import com.example.studentmanangement.entity.Teacher;
import com.example.studentmanangement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

    Teacher findByUser(User user);
}