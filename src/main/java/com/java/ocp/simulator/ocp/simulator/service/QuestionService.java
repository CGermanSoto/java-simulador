package com.java.ocp.simulator.ocp.simulator.service;

import com.java.ocp.simulator.ocp.simulator.mapper.QuestionMapper;
import com.java.ocp.simulator.ocp.simulator.model.entity.Question;
import com.java.ocp.simulator.ocp.simulator.model.response.QuestionResponse;
import com.java.ocp.simulator.ocp.simulator.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final QuestionMapper questionMapper;

    // Example method to get a question by ID
    public QuestionResponse getQuestionById(Long id) {
        Question entity = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with ID: " + id));
        return questionMapper.toResponse(entity);
    }

    // Example method to get all questions
    public String getAllQuestions() {
        // Logic to retrieve all questions
        return "All questions";
    }

    // Example method to add a new question
    public String addQuestion(String question) {
        // Logic to add a new question
        return "Added question: " + question;
    }

    // Example method to update an existing question
    public String updateQuestion(Long id, String question) {
        // Logic to update an existing question
        return "Updated question with ID: " + id + " to: " + question;
    }

    // Example method to delete a question by ID
    public void deleteQuestion(Long id) {
        // Logic to delete a question by its ID
        System.out.println("Deleted question with ID: " + id);
    }
}
