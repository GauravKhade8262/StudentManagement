package com.example.studentmanangment.service;

import com.example.studentmanangment.dto.CourseDto;

public interface CourseService {

    void addCourse(CourseDto dto);

    void updateCourse(int id, CourseDto dto);

    void deleteCourse(int id);

    Object getAllCourses();
}