package com.example.studentmanangment.service;

import com.example.studentmanangment.dto.TeacherProfileDto;

public interface TeacherService {

    void createProfile(TeacherProfileDto dto);

    void updateProfile(TeacherProfileDto dto);

    Object getMyProfile();
}