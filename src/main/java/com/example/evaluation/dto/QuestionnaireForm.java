package com.example.evaluation.dto;

import jakarta.validation.constraints.*;

public record QuestionnaireForm(
        Long id,
        @NotBlank(message = "El título es obligatorio")
        @Size(max = 120, message = "El título no puede exceder 120 caracteres")
        String title,
        @NotBlank(message = "La descripción es obligatoria")
        @Size(max = 250, message = "La descripción no puede exceder 250 caracteres")
        String description,
        @NotBlank(message = "La pregunta 1 es obligatoria")
        @Size(max = 250, message = "La pregunta 1 no puede exceder 250 caracteres")
        String questionOne,
        @NotBlank(message = "La pregunta 2 es obligatoria")
        @Size(max = 250, message = "La pregunta 2 no puede exceder 250 caracteres")
        String questionTwo,
        @NotBlank(message = "La pregunta 3 es obligatoria")
        @Size(max = 250, message = "La pregunta 3 no puede exceder 250 caracteres")
        String questionThree
) {}
