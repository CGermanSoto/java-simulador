package com.java.ocp.simulator.ocp.simulator.controller.impl;

import com.java.ocp.simulator.ocp.simulator.controller.QuestionControllerApi;
import com.java.ocp.simulator.ocp.simulator.model.request.QuestionRequest;
import com.java.ocp.simulator.ocp.simulator.model.response.QuestionResponse;
import com.java.ocp.simulator.ocp.simulator.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequiredArgsConstructor
public class QuestionController implements QuestionControllerApi {

    private final QuestionService questionService;

    @Override
    public QuestionResponse getQuestionById(Long id) {
        return questionService.getQuestionById(id);
    }

    @Override
    public List<QuestionResponse> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @Override
    public QuestionResponse addQuestion(QuestionRequest questionRequest) {
        return questionService.addQuestion(questionRequest);
    }

    @Override
    public QuestionResponse updateQuestion(QuestionRequest questionRequest) {
        return questionService.updateQuestion(questionRequest);
    }

    @Override
    public void deleteQuestion(Long id) {
        questionService.deleteQuestion(id);
    }

}
