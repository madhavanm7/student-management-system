package com.springboot.app.studentmanagementsystem.repository;

import com.springboot.app.studentmanagementsystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {


}
