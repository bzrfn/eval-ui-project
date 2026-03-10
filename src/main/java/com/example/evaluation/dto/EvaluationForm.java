package com.example.evaluation.dto;

import jakarta.validation.constraints.*;

public record EvaluationForm(
        Long id,
        @NotNull(message = "Debes seleccionar un estudiante")
        Long studentId,
        @NotNull(message = "Debes seleccionar un docente")
        Long teacherId,
        @NotNull(message = "Debes seleccionar un cuestionario")
        Long questionnaireId,
        @NotNull(message = "La respuesta 1 es obligatoria")
        @Min(value = 1, message = "La escala mínima es 1")
        @Max(value = 5, message = "La escala máxima es 5")
        Integer answerOne,
        @NotNull(message = "La respuesta 2 es obligatoria")
        @Min(value = 1, message = "La escala mínima es 1")
        @Max(value = 5, message = "La escala máxima es 5")
        Integer answerTwo,
        @NotNull(message = "La respuesta 3 es obligatoria")
        @Min(value = 1, message = "La escala mínima es 1")
        @Max(value = 5, message = "La escala máxima es 5")
        Integer answerThree,
        @NotBlank(message = "El comentario general es obligatorio")
        @Size(max = 500, message = "El comentario no puede exceder 500 caracteres")
        String generalComment
) {}
