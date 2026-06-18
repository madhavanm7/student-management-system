package com.springboot.app.studentmanagementsystem.service;

import com.springboot.app.studentmanagementsystem.entity.Student;

import java.util.*;

public interface StudentService {
    List<Student> getAllStudents();
    Student saveStudent(Student student);

    Student getStudentById(Long id);

    Student updateStudent(Student student);
}
