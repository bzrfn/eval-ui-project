package com.example.evaluation.service.impl;

import com.example.evaluation.dto.StudentForm;
import com.example.evaluation.entity.Student;
import com.example.evaluation.exception.BusinessException;
import com.example.evaluation.exception.ResourceNotFoundException;
import com.example.evaluation.repository.StudentRepository;
import com.example.evaluation.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Student findById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado con id " + id));
    }

    @Override
    public Student save(StudentForm form) {
        validateUniqueEmail(form.email(), null);
        Student student = Student.builder()
                .fullName(form.fullName())
                .email(form.email())
                .career(form.career())
                .semester(form.semester())
                .build();
        return studentRepository.save(student);
    }

    @Override
    public Student update(Long id, StudentForm form) {
        Student student = findById(id);
        validateUniqueEmail(form.email(), id);
        student.setFullName(form.fullName());
        student.setEmail(form.email());
        student.setCareer(form.career());
        student.setSemester(form.semester());
        return studentRepository.save(student);
    }

    @Override
    public void delete(Long id) {
        Student student = findById(id);
        studentRepository.delete(student);
    }

    private void validateUniqueEmail(String email, Long id) {
        boolean exists = id == null
                ? studentRepository.existsByEmailIgnoreCase(email)
                : studentRepository.existsByEmailIgnoreCaseAndIdNot(email, id);
        if (exists) {
            throw new BusinessException("Ya existe un estudiante con ese correo");
        }
    }
}
