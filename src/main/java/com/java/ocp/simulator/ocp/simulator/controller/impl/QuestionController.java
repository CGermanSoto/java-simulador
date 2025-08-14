package com.java.ocp.simulator.ocp.simulator.controller.impl;

import com.java.ocp.simulator.ocp.simulator.controller.QuestionControllerApi;
import com.java.ocp.simulator.ocp.simulator.model.response.QuestionResponse;
import com.java.ocp.simulator.ocp.simulator.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
public class QuestionController implements QuestionControllerApi {

    private final QuestionService questionService;

    @Override
    public QuestionResponse getQuestionById(Long id) {
        return questionService.getQuestionById(id);
    }

    @Override
    public String getAllQuestions() {
        return "";
    }

    @Override
    public String addQuestion(String question) {
        return "";
    }

    @Override
    public String updateQuestion(Long id, String question) {
        return "";
    }

    @Override
    public void deleteQuestion(Long id) {

    }
}
