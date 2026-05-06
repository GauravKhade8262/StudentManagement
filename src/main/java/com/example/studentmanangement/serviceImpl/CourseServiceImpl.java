package com.example.studentmanangement.serviceImpl;

import com.example.studentmanangement.dto.CourseDto;
import com.example.studentmanangement.entity.Course;
import com.example.studentmanangement.repository.CourseRepository;
import com.example.studentmanangement.service.CourseService;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public void addCourse(CourseDto dto) {

        Course course = new Course();
        course.setCourseName(dto.getCourseName());
        course.setDescription(dto.getDescription());
        course.setFees(dto.getFees());
        course.setDuration(dto.getDuration());

        courseRepository.save(course);
    }

    @Override
    public Object getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public void updateCourse(int id, CourseDto dto) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setCourseName(dto.getCourseName());
        course.setFees(dto.getFees());

        courseRepository.save(course);
    }

    @Override
    public void deleteCourse(int id) {
        courseRepository.deleteById(id);
    }
}