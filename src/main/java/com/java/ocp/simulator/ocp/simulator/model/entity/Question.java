package com.java.ocp.simulator.ocp.simulator.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@RequiredArgsConstructor
@Table(name = "question")
public class Question {

    @Id
    @SequenceGenerator( name = "question_seq", sequenceName = "question_seq", allocationSize = 1)
    @Column(name = "id_question")
    private Long idQuestion;

    @Column(name = "text", nullable = false)
    private String text;

    @Column(name = "code")
    private String code;

    @Column(name = "correct_answer", nullable = false)
    private String correctAnswer;
}
