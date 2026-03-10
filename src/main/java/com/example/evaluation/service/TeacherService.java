package com.example.evaluation.service;

import com.example.evaluation.dto.TeacherForm;
import com.example.evaluation.entity.Teacher;

import java.util.List;

public interface TeacherService {
    List<Teacher> findAll();
    Teacher findById(Long id);
    Teacher save(TeacherForm form);
    Teacher update(Long id, TeacherForm form);
    void delete(Long id);
}
