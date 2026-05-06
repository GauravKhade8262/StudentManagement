package com.example.studentmanangement.service;

import com.example.studentmanangement.dto.TeacherProfileDto;

public interface TeacherService {

    void createProfile(TeacherProfileDto dto);

    void updateProfile(TeacherProfileDto dto);

    Object getMyProfile();
}