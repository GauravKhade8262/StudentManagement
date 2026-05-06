package com.example.studentmanangement.service;

import com.example.studentmanangement.dto.StudentProfileDto;

public interface StudentService {

    void createProfile(StudentProfileDto dto);

    void updateProfile(StudentProfileDto dto);

    Object getMyProfile();

    void selectCourse(int courseId);
}