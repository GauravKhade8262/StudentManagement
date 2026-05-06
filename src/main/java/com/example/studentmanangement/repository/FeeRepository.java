package com.example.studentmanangement.repository;

import com.example.studentmanangement.entity.Fee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeeRepository extends JpaRepository<Fee, Integer> {

    List<Fee> findByStudentId(int studentId);
}