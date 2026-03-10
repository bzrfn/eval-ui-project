package com.example.evaluation.controller;

import com.example.evaluation.dto.EvaluationView;
import com.example.evaluation.entity.Questionnaire;
import com.example.evaluation.entity.Student;
import com.example.evaluation.entity.Teacher;
import com.example.evaluation.service.EvaluationService;
import com.example.evaluation.service.QuestionnaireService;
import com.example.evaluation.service.StudentService;
import com.example.evaluation.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {

    private final StudentService studentService;
    private final TeacherService teacherService;
    private final QuestionnaireService questionnaireService;
    private final EvaluationService evaluationService;

    @GetMapping("/students")
    public List<Student> students() {
        return studentService.findAll();
    }

    @GetMapping("/teachers")
    public List<Teacher> teachers() {
        return teacherService.findAll();
    }

    @GetMapping("/questionnaires")
    public List<Questionnaire> questionnaires() {
        return questionnaireService.findAll();
    }

    @GetMapping("/evaluations")
    public List<EvaluationView> evaluations() {
        return evaluationService.findAll();
    }

    @GetMapping("/summary")
    public Map<String, Integer> summary() {
        return Map.of(
                "students", studentService.findAll().size(),
                "teachers", teacherService.findAll().size(),
                "questionnaires", questionnaireService.findAll().size(),
                "evaluations", evaluationService.findAll().size()
        );
    }
}
