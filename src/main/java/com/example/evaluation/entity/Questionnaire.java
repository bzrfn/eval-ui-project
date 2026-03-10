package com.example.evaluation.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "questionnaires")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Questionnaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String title;

    @Column(nullable = false, length = 250)
    private String description;

    @Column(nullable = false, length = 250)
    private String questionOne;

    @Column(nullable = false, length = 250)
    private String questionTwo;

    @Column(nullable = false, length = 250)
    private String questionThree;
}