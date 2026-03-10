package com.example.evaluation.mapper;

import com.example.evaluation.dto.QuestionnaireForm;
import com.example.evaluation.entity.Questionnaire;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface QuestionnaireMapper {
    Questionnaire toEntity(QuestionnaireForm form);
    void updateEntityFromForm(QuestionnaireForm form, @MappingTarget Questionnaire questionnaire);
}
