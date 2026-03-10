package com.example.evaluation.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EvaluationView(
        Long id,
        String studentName,
        String teacherName,
        String questionnaireTitle,
        Integer answerOne,
        Integer answerTwo,
        Integer answerThree,
        String generalComment,
        BigDecimal finalScore,
        LocalDateTime createdAt
) {}
