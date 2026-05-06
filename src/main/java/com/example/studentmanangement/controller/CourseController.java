package com.example.studentmanangement.controller;

import com.example.studentmanangement.dto.CourseDto;
import com.example.studentmanangement.service.CourseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public String addCourse(@RequestBody CourseDto dto) {
        courseService.addCourse(dto);
        return "Course added";
    }

    @PutMapping("/{id}")
    public String updateCourse(@PathVariable int id, @RequestBody CourseDto dto) {
        courseService.updateCourse(id, dto);
        return "Course updated";
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable int id) {
        courseService.deleteCourse(id);
        return "Course deleted";
    }
    @GetMapping
    public Object getAllCourses() {
        return courseService.getAllCourses();
    }
}