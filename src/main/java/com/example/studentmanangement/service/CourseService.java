package com.example.studentmanangement.service;

import com.example.studentmanangement.dto.CourseDto;

public interface CourseService {

    void addCourse(CourseDto dto);

    void updateCourse(int id, CourseDto dto);

    void deleteCourse(int id);

    Object getAllCourses();
}