package com.example.studentmanangement.serviceImpl;

import com.example.studentmanangement.dto.TeacherProfileDto;
import com.example.studentmanangement.entity.Teacher;
import com.example.studentmanangement.repository.TeacherRepository;
import com.example.studentmanangement.service.TeacherService;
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