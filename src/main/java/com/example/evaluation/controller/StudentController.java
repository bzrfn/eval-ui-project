package com.example.evaluation.controller;

import com.example.evaluation.dto.StudentForm;
import com.example.evaluation.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", studentService.findAll());
        return "students/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("studentForm", new StudentForm(null, "", "", "", 1));
        model.addAttribute("formTitle", "Nuevo estudiante");
        model.addAttribute("action", "/students");
        return "students/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("studentForm") StudentForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Nuevo estudiante");
            model.addAttribute("action", "/students");
            return "students/form";
        }
        studentService.save(form);
        redirectAttributes.addFlashAttribute("successMessage", "Estudiante registrado correctamente");
        return "redirect:/students";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        var student = studentService.findById(id);
        model.addAttribute("studentForm", new StudentForm(student.getId(), student.getFullName(), student.getEmail(), student.getCareer(), student.getSemester()));
        model.addAttribute("formTitle", "Editar estudiante");
        model.addAttribute("action", "/students/" + id);
        return "students/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("studentForm") StudentForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Editar estudiante");
            model.addAttribute("action", "/students/" + id);
            return "students/form";
        }
        studentService.update(id, form);
        redirectAttributes.addFlashAttribute("successMessage", "Estudiante actualizado correctamente");
        return "redirect:/students";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        studentService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Estudiante eliminado correctamente");
        return "redirect:/students";
    }
}
