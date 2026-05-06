package com.example.studentmanangement.controller;

import com.example.studentmanangement.dto.StudentProfileDto;
import com.example.studentmanangement.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/profile")
    public String createProfile(@RequestBody StudentProfileDto dto) {
        studentService.createProfile(dto);
        return "Profile created";
    }

    @PutMapping("/profile")
    public String updateProfile(@RequestBody StudentProfileDto dto) {
        studentService.updateProfile(dto);
        return "Profile updated";
    }

    @GetMapping("/profile")
    public Object getProfile() {
        return studentService.getMyProfile();
    }

    @PostMapping("/course/{courseId}")
    public String selectCourse(@PathVariable int courseId) {
        studentService.selectCourse(courseId);
        return "Course selected";
    }
}