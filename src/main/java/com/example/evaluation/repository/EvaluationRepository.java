package com.example.evaluation.repository;

import com.example.evaluation.entity.Evaluation;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    @Override
    @EntityGraph(attributePaths = {"student", "teacher", "questionnaire"})
    List<Evaluation> findAll();

    @EntityGraph(attributePaths = {"student", "teacher", "questionnaire"})
    java.util.Optional<Evaluation> findWithDetailsById(Long id);
}
