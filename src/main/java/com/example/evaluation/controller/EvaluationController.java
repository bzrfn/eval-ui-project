package com.example.evaluation.controller;

import com.example.evaluation.dto.EvaluationForm;
import com.example.evaluation.service.EvaluationService;
import com.example.evaluation.service.QuestionnaireService;
import com.example.evaluation.service.StudentService;
import com.example.evaluation.service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/evaluations")
@RequiredArgsConstructor
public class EvaluationController {

    private final EvaluationService evaluationService;
    private final StudentService studentService;
    private final TeacherService teacherService;
    private final QuestionnaireService questionnaireService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("evaluations", evaluationService.findAll());
        return "evaluations/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        loadCatalogs(model);
        model.addAttribute("evaluationForm", new EvaluationForm(null, null, null, null, null, null, null, ""));
        return "evaluations/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("evaluationForm") EvaluationForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            loadCatalogs(model);
            return "evaluations/form";
        }

        evaluationService.save(form);
        redirectAttributes.addFlashAttribute("successMessage", "Evaluación registrada correctamente");
        return "redirect:/evaluations";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        evaluationService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Evaluación eliminada correctamente");
        return "redirect:/evaluations";
    }

    private void loadCatalogs(Model model) {
        model.addAttribute("students", studentService.findAll());
        model.addAttribute("teachers", teacherService.findAll());
        model.addAttribute("questionnaires", questionnaireService.findAll());
    }
}