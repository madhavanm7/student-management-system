package com.springboot.app.studentmanagementsystem.service.impl;

import com.springboot.app.studentmanagementsystem.entity.Student;
import com.springboot.app.studentmanagementsystem.repository.StudentRepository;
import com.springboot.app.studentmanagementsystem.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceimpl implements StudentService {
    private StudentRepository studentRepository;

    public StudentServiceimpl(StudentRepository studentRepository) {
        super();
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
