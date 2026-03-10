package com.example.evaluation.service;

import com.example.evaluation.dto.EvaluationForm;
import com.example.evaluation.dto.EvaluationView;

import java.util.List;

public interface EvaluationService {
    List<EvaluationView> findAll();
    EvaluationView findById(Long id);
    void save(EvaluationForm form);
    void delete(Long id);
}
