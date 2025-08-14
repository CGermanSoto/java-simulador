package com.java.ocp.simulator.ocp.simulator.mapper;

import com.java.ocp.simulator.ocp.simulator.model.entity.Question;
import com.java.ocp.simulator.ocp.simulator.model.request.QuestionRequest;
import com.java.ocp.simulator.ocp.simulator.model.response.QuestionResponse;
import org.springframework.stereotype.Component;

@Component
public class QuestionMapper {

    public QuestionResponse toResponse(Question entity) {
        if (entity == null) return null;
        return mapToResponse(entity);
    }

    private QuestionResponse mapToResponse(Question entity) {
        return QuestionResponse.builder()
                .idQuestion(entity.getIdQuestion())
                .text(entity.getText())
                .code(entity.getCode())
                .correctAnswer(entity.getCorrectAnswer())
                .build();
    }

    public Question toEntity(QuestionRequest question) {
        if (question == null) return null;
        return mapToEntity(question);
    }

    private Question mapToEntity(QuestionRequest question) {
        return Question.builder()
                .text(question.getText())
                .code(question.getCode())
                .correctAnswer(question.getCorrectAnswer())
                .build();
    }
}