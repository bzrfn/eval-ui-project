package com.example.evaluation.controller;

import com.example.evaluation.service.EvaluationService;
import com.example.evaluation.service.QuestionnaireService;
import com.example.evaluation.service.StudentService;
import com.example.evaluation.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final StudentService studentService;
    private final TeacherService teacherService;
    private final QuestionnaireService questionnaireService;
    private final EvaluationService evaluationService;

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("studentCount", studentService.findAll().size());
        model.addAttribute("teacherCount", teacherService.findAll().size());
        model.addAttribute("questionnaireCount", questionnaireService.findAll().size());
        model.addAttribute("evaluationCount", evaluationService.findAll().size());
        model.addAttribute("evaluations", evaluationService.findAll());
        return "dashboard";
    }
}
