package com.example.studentmanangement.serviceImpl;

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
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    // 🧾 CREATE PROFILE
    @Override
    public void createProfile(StudentProfileDto dto) {

        List<User> users = userRepository.findAll();

        if (users.isEmpty()) {
            throw new RuntimeException("Please signup first");
        }

        User user = users.get(0);

        // ❗ prevent duplicate profile
        boolean exists = studentRepository.findAll().stream()
                .anyMatch(s -> s.getUser().getId() == user.getId());

        if (exists) {
            throw new RuntimeException("Profile already exists");
        }

        Student student = new Student();

        student.setUser(user);

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setAddress(dto.getAddress());
        student.setEducation(dto.getEducation());
        student.setAge(dto.getAge());
        student.setGender(dto.getGender());
        student.setDateOfBirth(dto.getDateOfBirth());
        student.setAadhaarNumber(dto.getAadhaarNumber());

        studentRepository.save(student);
    }

    // 📚 SELECT COURSE
    @Override
    public void selectCourse(int courseId) {

        Student student = getLoggedInStudent();

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (student.getCourses() == null) {
            student.setCourses(new ArrayList<>());
        }

        // ❗ prevent duplicate course
        if (student.getCourses().contains(course)) {
            throw new RuntimeException("Course already selected");
        }

        student.getCourses().add(course);

        studentRepository.save(student);
    }

    // 👤 GET PROFILE
    @Override
    public Object getMyProfile() {
        return getLoggedInStudent();
    }

    // ✏️ UPDATE PROFILE
    @Override
    public void updateProfile(StudentProfileDto dto) {

        Student student = getLoggedInStudent();

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setAddress(dto.getAddress());

        studentRepository.save(student);
    }

    // 🔐 TEMP LOGIN USER (IMPORTANT NOTE BELOW)
    private Student getLoggedInStudent() {

        List<Student> students = studentRepository.findAll();

        if (students.isEmpty()) {
            throw new RuntimeException("No student found. Please create profile first.");
        }

        return students.get(0);
    }
}