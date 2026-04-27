package com.example.studentmanangment.service;

import com.example.studentmanangment.dto.StudentProfileDto;

public interface StudentService {

    void createProfile(StudentProfileDto dto);

    void updateProfile(StudentProfileDto dto);

    Object getMyProfile();

    void selectCourse(int courseId);
}