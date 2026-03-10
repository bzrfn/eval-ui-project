package com.example.evaluation.config;

import com.example.evaluation.dto.EvaluationForm;
import com.example.evaluation.dto.QuestionnaireForm;
import com.example.evaluation.dto.StudentForm;
import com.example.evaluation.dto.TeacherForm;
import com.example.evaluation.service.EvaluationService;
import com.example.evaluation.service.QuestionnaireService;
import com.example.evaluation.service.StudentService;
import com.example.evaluation.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final StudentService studentService;
    private final TeacherService teacherService;
    private final QuestionnaireService questionnaireService;
    private final EvaluationService evaluationService;

    @Bean
    CommandLineRunner seedData() {
        return args -> {
            if (studentService.findAll().isEmpty()) {
                studentService.save(new StudentForm(null, "Brandon Bernal", "brandon@utvt.edu.mx", "Ingeniería en Desarrollo de Software", 8));
                studentService.save(new StudentForm(null, "Andrea Gómez", "andrea@utvt.edu.mx", "Ingeniería en Desarrollo de Software", 7));
            }

            if (teacherService.findAll().isEmpty()) {
                teacherService.save(new TeacherForm(null, "Dr. Juan Pérez", "juan.perez@utvt.edu.mx", "Tecnologías de la Información", "Backend y Bases de Datos"));
                teacherService.save(new TeacherForm(null, "Mtra. Laura Sánchez", "laura.sanchez@utvt.edu.mx", "Tecnologías de la Información", "Arquitectura de Software"));
            }

            if (questionnaireService.findAll().isEmpty()) {
                questionnaireService.save(new QuestionnaireForm(
                        null,
                        "Cuestionario de Desempeño Académico",
                        "Instrumento base para evaluar competencias docentes",
                        "¿El docente explica claramente los temas?",
                        "¿El docente resuelve dudas oportunamente?",
                        "¿El docente fomenta la participación del grupo?"
                ));
            }

            if (evaluationService.findAll().isEmpty()) {
                evaluationService.save(new EvaluationForm(null, 1L, 1L, 1L, 5, 4, 5,
                        "Docente con dominio técnico y buena claridad al exponer."));
            }
        };
    }
}
