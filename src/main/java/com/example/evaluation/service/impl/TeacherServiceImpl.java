package com.example.evaluation.service.impl;

import com.example.evaluation.dto.TeacherForm;
import com.example.evaluation.entity.Teacher;
import com.example.evaluation.exception.BusinessException;
import com.example.evaluation.exception.ResourceNotFoundException;
import com.example.evaluation.repository.TeacherRepository;
import com.example.evaluation.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Teacher> findAll() {
        return teacherRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Teacher findById(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Docente no encontrado con id " + id));
    }

    @Override
    public Teacher save(TeacherForm form) {
        validateUniqueEmail(form.email(), null);
        Teacher teacher = Teacher.builder()
                .fullName(form.fullName())
                .email(form.email())
                .department(form.department())
                .specialty(form.specialty())
                .build();
        return teacherRepository.save(teacher);
    }

    @Override
    public Teacher update(Long id, TeacherForm form) {
        Teacher teacher = findById(id);
        validateUniqueEmail(form.email(), id);
        teacher.setFullName(form.fullName());
        teacher.setEmail(form.email());
        teacher.setDepartment(form.department());
        teacher.setSpecialty(form.specialty());
        return teacherRepository.save(teacher);
    }

    @Override
    public void delete(Long id) {
        Teacher teacher = findById(id);
        teacherRepository.delete(teacher);
    }

    private void validateUniqueEmail(String email, Long id) {
        boolean exists = id == null
                ? teacherRepository.existsByEmailIgnoreCase(email)
                : teacherRepository.existsByEmailIgnoreCaseAndIdNot(email, id);
        if (exists) {
            throw new BusinessException("Ya existe un docente con ese correo");
        }
    }
}
