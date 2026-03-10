package com.example.evaluation.service.impl;

import com.example.evaluation.dto.EvaluationForm;
import com.example.evaluation.dto.EvaluationView;
import com.example.evaluation.entity.Evaluation;
import com.example.evaluation.entity.Questionnaire;
import com.example.evaluation.entity.Student;
import com.example.evaluation.entity.Teacher;
import com.example.evaluation.exception.ResourceNotFoundException;
import com.example.evaluation.repository.EvaluationRepository;
import com.example.evaluation.service.EvaluationService;
import com.example.evaluation.service.QuestionnaireService;
import com.example.evaluation.service.StudentService;
import com.example.evaluation.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EvaluationServiceImpl implements EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final StudentService studentService;
    private final TeacherService teacherService;
    private final QuestionnaireService questionnaireService;

    @Override
    @Transactional(readOnly = true)
    public List<EvaluationView> findAll() {
        return evaluationRepository.findAll().stream().map(this::toView).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EvaluationView findById(Long id) {
        Evaluation evaluation = evaluationRepository.findWithDetailsById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evaluación no encontrada con id " + id));
        return toView(evaluation);
    }

    @Override
    public void save(EvaluationForm form) {
        Student student = studentService.findById(form.studentId());
        Teacher teacher = teacherService.findById(form.teacherId());
        Questionnaire questionnaire = questionnaireService.findById(form.questionnaireId());

        BigDecimal finalScore = BigDecimal.valueOf(form.answerOne() + form.answerTwo() + form.answerThree())
                .divide(BigDecimal.valueOf(3), 2, RoundingMode.HALF_UP);

        Evaluation evaluation = Evaluation.builder()
                .student(student)
                .teacher(teacher)
                .questionnaire(questionnaire)
                .answerOne(form.answerOne())
                .answerTwo(form.answerTwo())
                .answerThree(form.answerThree())
                .generalComment(form.generalComment())
                .finalScore(finalScore)
                .createdAt(LocalDateTime.now())
                .build();

        evaluationRepository.save(evaluation);
    }

    @Override
    public void delete(Long id) {
        Evaluation evaluation = evaluationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evaluación no encontrada con id " + id));
        evaluationRepository.delete(evaluation);
    }

    private EvaluationView toView(Evaluation evaluation) {
        return new EvaluationView(
                evaluation.getId(),
                evaluation.getStudent().getFullName(),
                evaluation.getTeacher().getFullName(),
                evaluation.getQuestionnaire().getTitle(),
                evaluation.getAnswerOne(),
                evaluation.getAnswerTwo(),
                evaluation.getAnswerThree(),
                evaluation.getGeneralComment(),
                evaluation.getFinalScore(),
                evaluation.getCreatedAt()
        );
    }
}
