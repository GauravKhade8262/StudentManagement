package com.example.studentmanangement.repository;

import com.example.studentmanangement.entity.Student;
import com.example.studentmanangement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    Student findByUser(User user);
}