package com.java.ocp.simulator.ocp.simulator.model.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuestionResponse {
    private Long idQuestion;
    private String text;
    private String code;
    private String correctAnswer;
}
