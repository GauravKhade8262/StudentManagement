package com.example.studentmanangment.repository;

import com.example.studentmanangment.entity.Student;
import com.example.studentmanangment.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    Student findByUser(User user);
}