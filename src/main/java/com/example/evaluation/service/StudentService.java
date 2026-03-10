package com.example.evaluation.service;

import com.example.evaluation.dto.StudentForm;
import com.example.evaluation.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> findAll();
    Student findById(Long id);
    Student save(StudentForm form);
    Student update(Long id, StudentForm form);
    void delete(Long id);
}
