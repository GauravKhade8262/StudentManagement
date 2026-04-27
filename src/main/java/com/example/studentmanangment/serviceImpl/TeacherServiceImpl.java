package com.example.studentmanangment.serviceImpl;

import com.example.studentmanangment.dto.TeacherProfileDto;
import com.example.studentmanangment.entity.Teacher;
import com.example.studentmanangment.repository.TeacherRepository;
import com.example.studentmanangment.service.TeacherService;
import org.springframework.stereotype.Service;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public void createProfile(TeacherProfileDto dto) {

        Teacher teacher = new Teacher();
        teacher.setFirstName(dto.getFirstName());
        teacher.setLastName(dto.getLastName());
        teacher.setPhoneNumber(dto.getPhoneNumber());

        teacherRepository.save(teacher);
    }

    @Override
    public void updateProfile(TeacherProfileDto dto) {

        Teacher teacher = getLoggedInTeacher();
        teacher.setFirstName(dto.getFirstName());
        teacher.setLastName(dto.getLastName());
        teacher.setPhoneNumber(dto.getPhoneNumber());

        teacherRepository.save(teacher);
    }

    @Override
    public Object getMyProfile() {
        return getLoggedInTeacher();
    }

    private Teacher getLoggedInTeacher() {
        return teacherRepository.findAll().get(0);
    }
}