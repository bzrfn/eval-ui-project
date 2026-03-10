package com.example.evaluation.dto;

import jakarta.validation.constraints.*;

public record StudentForm(
        Long id,
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 120, message = "El nombre no puede exceder 120 caracteres")
        String fullName,
        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "El correo no es válido")
        @Size(max = 120, message = "El correo no puede exceder 120 caracteres")
        String email,
        @NotBlank(message = "La carrera es obligatoria")
        @Size(max = 120, message = "La carrera no puede exceder 120 caracteres")
        String career,
        @NotNull(message = "El cuatrimestre/semestre es obligatorio")
        @Min(value = 1, message = "El semestre mínimo es 1")
        @Max(value = 12, message = "El semestre máximo es 12")
        Integer semester
) {}
