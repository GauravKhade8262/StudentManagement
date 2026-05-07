package com.example.studentmanangement.serviceImpl;

import com.example.studentmanangement.config.AuthUtil;
import com.example.studentmanangement.dto.StudentProfileDto;
import com.example.studentmanangement.entity.Course;
import com.example.studentmanangement.entity.Student;
import com.example.studentmanangement.entity.User;
import com.example.studentmanangement.repository.CourseRepository;
import com.example.studentmanangement.repository.StudentRepository;
import com.example.studentmanangement.repository.UserRepository;
import com.example.studentmanangement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final AuthUtil authUtil; // ✅ inject

    public StudentServiceImpl(StudentRepository studentRepository,
                              UserRepository userRepository,
                              CourseRepository courseRepository,
                              AuthUtil authUtil) {
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.authUtil = authUtil;
    }

    // ✅ fixed — gets logged-in user from JWT
    private Student getLoggedInStudent() {
        User user = authUtil.getLoggedInUser();
        return studentRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("No student found. Please create profile first."));
    }

    @Override
    public void createProfile(StudentProfileDto dto) {
        User user = authUtil.getLoggedInUser(); // ✅ fixed — links to correct user

        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setAddress(dto.getAddress());
        student.setEducation(dto.getEducation());
        student.setAge(dto.getAge());
        student.setGender(dto.getGender());
        student.setAadhaarNumber(dto.getAadhaarNumber());
        student.setDateOfBirth(dto.getDateOfBirth());
        student.setUser(user); // ✅ correct user

        studentRepository.save(student);
    }

    @Override
    public void updateProfile(StudentProfileDto dto) {
        Student student = getLoggedInStudent(); // ✅ correct student

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setAddress(dto.getAddress());
        student.setEducation(dto.getEducation());
        student.setAge(dto.getAge());
        student.setGender(dto.getGender());
        student.setAadhaarNumber(dto.getAadhaarNumber());

        studentRepository.save(student);
    }

    @Override
    public Object getMyProfile() {
        return getLoggedInStudent(); // ✅ correct student
    }

    @Override
    public void selectCourse(int courseId) {
        Student student = getLoggedInStudent(); // ✅ correct student

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.getCourses().add(course);
        studentRepository.save(student);
    }
}