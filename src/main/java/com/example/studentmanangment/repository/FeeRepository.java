package com.example.studentmanangment.repository;

import com.example.studentmanangment.entity.Fee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeeRepository extends JpaRepository<Fee, Integer> {

    List<Fee> findByStudentId(int studentId);
}