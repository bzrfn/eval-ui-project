package com.example.evaluation.controller;

import com.example.evaluation.dto.TeacherForm;
import com.example.evaluation.service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("teachers", teacherService.findAll());
        return "teachers/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("teacherForm", new TeacherForm(null, "", "", "", ""));
        model.addAttribute("formTitle", "Nuevo docente");
        model.addAttribute("action", "/teachers");
        return "teachers/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("teacherForm") TeacherForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Nuevo docente");
            model.addAttribute("action", "/teachers");
            return "teachers/form";
        }
        teacherService.save(form);
        redirectAttributes.addFlashAttribute("successMessage", "Docente registrado correctamente");
        return "redirect:/teachers";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        var teacher = teacherService.findById(id);
        model.addAttribute("teacherForm", new TeacherForm(teacher.getId(), teacher.getFullName(), teacher.getEmail(), teacher.getDepartment(), teacher.getSpecialty()));
        model.addAttribute("formTitle", "Editar docente");
        model.addAttribute("action", "/teachers/" + id);
        return "teachers/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("teacherForm") TeacherForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Editar docente");
            model.addAttribute("action", "/teachers/" + id);
            return "teachers/form";
        }
        teacherService.update(id, form);
        redirectAttributes.addFlashAttribute("successMessage", "Docente actualizado correctamente");
        return "redirect:/teachers";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        teacherService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Docente eliminado correctamente");
        return "redirect:/teachers";
    }
}
