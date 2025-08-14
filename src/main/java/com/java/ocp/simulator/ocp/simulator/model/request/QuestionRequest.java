package com.java.ocp.simulator.ocp.simulator.model.request;

import lombok.Data;

@Data
public class QuestionRequest {
    private String text;
    private String code;
    private String correctAnswer;
}
