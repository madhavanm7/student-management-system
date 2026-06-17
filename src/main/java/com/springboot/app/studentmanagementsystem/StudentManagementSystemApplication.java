package com.springboot.app.studentmanagementsystem;

import com.springboot.app.studentmanagementsystem.entity.Student;
import com.springboot.app.studentmanagementsystem.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentManagementSystemApplication implements CommandLineRunner {

    public static void main(String[] args) {

        SpringApplication.run(StudentManagementSystemApplication.class, args);
    }

    @Autowired
    private StudentRepository studentRepository;


    @Override
    public void run(String... args) throws Exception {
        Student s1 = new Student("Raj", "Mohan", "rajmohan@gmail.com");
        studentRepository.save(s1);

        Student s2 = new Student("Madhu", "Balan", "madhubalan@gmail.com");
        studentRepository.save(s2);

        Student s3 = new Student("Pradeep", "Kumar", "pradeepkumar@gmail.com");
        studentRepository.save(s3);
    }
}
