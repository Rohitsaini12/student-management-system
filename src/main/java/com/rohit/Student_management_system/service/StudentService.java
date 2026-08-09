package com.rohit.Student_management_system.service;

import com.rohit.Student_management_system.entity.Student;

import java.util.List;

public interface StudentService {

    void saveStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    void deleteStudentById(Long id);

    void updateStudent(Student student);
}