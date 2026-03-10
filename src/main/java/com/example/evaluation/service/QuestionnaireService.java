package com.example.evaluation.service;

import com.example.evaluation.dto.QuestionnaireForm;
import com.example.evaluation.entity.Questionnaire;

import java.util.List;

public interface QuestionnaireService {
    List<Questionnaire> findAll();
    Questionnaire findById(Long id);
    Questionnaire save(QuestionnaireForm form);
    Questionnaire update(Long id, QuestionnaireForm form);
    void delete(Long id);
}
