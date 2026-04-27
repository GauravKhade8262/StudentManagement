package com.example.studentmanangment.repository;

import com.example.studentmanangment.entity.Teacher;
import com.example.studentmanangment.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

    Teacher findByUser(User user);
}