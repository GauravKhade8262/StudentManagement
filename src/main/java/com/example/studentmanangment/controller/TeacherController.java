package com.example.studentmanangment.controller;

import com.example.studentmanangment.dto.TeacherProfileDto;
import com.example.studentmanangment.service.TeacherService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teacher")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping("/profile")
    public String createProfile(@RequestBody TeacherProfileDto dto) {
        teacherService.createProfile(dto);
        return "Profile created";
    }

    @PutMapping("/profile")
    public String updateProfile(@RequestBody TeacherProfileDto dto) {
        teacherService.updateProfile(dto);
        return "Profile updated";
    }

    @GetMapping("/profile")
    public Object getProfile() {
        return teacherService.getMyProfile();
    }
}