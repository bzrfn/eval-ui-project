package com.example.evaluation.service.impl;

import com.example.evaluation.dto.QuestionnaireForm;
import com.example.evaluation.entity.Questionnaire;
import com.example.evaluation.exception.ResourceNotFoundException;
import com.example.evaluation.mapper.QuestionnaireMapper;
import com.example.evaluation.repository.QuestionnaireRepository;
import com.example.evaluation.service.QuestionnaireService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class QuestionnaireServiceImpl implements QuestionnaireService {

    private final QuestionnaireRepository questionnaireRepository;
    private final QuestionnaireMapper questionnaireMapper;

    @Override
    @Transactional(readOnly = true)
    public List<Questionnaire> findAll() {
        return questionnaireRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Questionnaire findById(Long id) {
        return questionnaireRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cuestionario no encontrado con id " + id));
    }

    @Override
    public Questionnaire save(QuestionnaireForm form) {
        return questionnaireRepository.save(questionnaireMapper.toEntity(form));
    }

    @Override
    public Questionnaire update(Long id, QuestionnaireForm form) {
        Questionnaire questionnaire = findById(id);
        questionnaireMapper.updateEntityFromForm(form, questionnaire);
        return questionnaireRepository.save(questionnaire);
    }

    @Override
    public void delete(Long id) {
        Questionnaire questionnaire = findById(id);
        questionnaireRepository.delete(questionnaire);
    }
}
