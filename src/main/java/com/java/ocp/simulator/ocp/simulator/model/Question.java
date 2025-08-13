package com.java.ocp.simulator.ocp.simulator.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.RequiredArgsConstructor;

@Entity
@RequiredArgsConstructor
@Table(name = "question")
public class Question {

    private Long idQuestion;

    private String text;

    private String code;

    private String correctAnswer;
}
