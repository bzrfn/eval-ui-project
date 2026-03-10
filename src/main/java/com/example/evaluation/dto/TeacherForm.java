package com.example.evaluation.dto;

import jakarta.validation.constraints.*;

public record TeacherForm(
        Long id,
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 120, message = "El nombre no puede exceder 120 caracteres")
        String fullName,
        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "El correo no es válido")
        @Size(max = 120, message = "El correo no puede exceder 120 caracteres")
        String email,
        @NotBlank(message = "El departamento es obligatorio")
        @Size(max = 120, message = "El departamento no puede exceder 120 caracteres")
        String department,
        @NotBlank(message = "La especialidad es obligatoria")
        @Size(max = 120, message = "La especialidad no puede exceder 120 caracteres")
        String specialty
) {}
