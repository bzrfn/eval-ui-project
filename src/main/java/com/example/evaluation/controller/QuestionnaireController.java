package com.example.evaluation.controller;

import com.example.evaluation.dto.QuestionnaireForm;
import com.example.evaluation.service.QuestionnaireService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/questionnaires")
@RequiredArgsConstructor
public class QuestionnaireController {

    private final QuestionnaireService questionnaireService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("questionnaires", questionnaireService.findAll());
        return "questionnaires/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("questionnaireForm", new QuestionnaireForm(null, "", "", "", "", ""));
        model.addAttribute("formTitle", "Nuevo cuestionario");
        model.addAttribute("action", "/questionnaires");
        return "questionnaires/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("questionnaireForm") QuestionnaireForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Nuevo cuestionario");
            model.addAttribute("action", "/questionnaires");
            return "questionnaires/form";
        }
        questionnaireService.save(form);
        redirectAttributes.addFlashAttribute("successMessage", "Cuestionario registrado correctamente");
        return "redirect:/questionnaires";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        var q = questionnaireService.findById(id);
        model.addAttribute("questionnaireForm", new QuestionnaireForm(q.getId(), q.getTitle(), q.getDescription(), q.getQuestionOne(), q.getQuestionTwo(), q.getQuestionThree()));
        model.addAttribute("formTitle", "Editar cuestionario");
        model.addAttribute("action", "/questionnaires/" + id);
        return "questionnaires/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("questionnaireForm") QuestionnaireForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Editar cuestionario");
            model.addAttribute("action", "/questionnaires/" + id);
            return "questionnaires/form";
        }
        questionnaireService.update(id, form);
        redirectAttributes.addFlashAttribute("successMessage", "Cuestionario actualizado correctamente");
        return "redirect:/questionnaires";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        questionnaireService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Cuestionario eliminado correctamente");
        return "redirect:/questionnaires";
    }
}
