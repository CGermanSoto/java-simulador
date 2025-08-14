package com.java.ocp.simulator.ocp.simulator.service;

import com.java.ocp.simulator.ocp.simulator.mapper.QuestionMapper;
import com.java.ocp.simulator.ocp.simulator.model.entity.Question;
import com.java.ocp.simulator.ocp.simulator.model.response.QuestionResponse;
import com.java.ocp.simulator.ocp.simulator.repository.QuestionRepository;
import com.java.ocp.simulator.ocp.simulator.utils.Constants;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final QuestionMapper questionMapper;

    // Example method to get a question by ID
    public QuestionResponse getQuestionById(Long id) {
        Question entity = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(Constants.NO_QUESTIONS_FOUND + id));
        return questionMapper.toResponse(entity);
    }

    // Example method to get all questions
    public List<QuestionResponse> getAllQuestions() {
        List<Question> entity = questionRepository.findAll();
        if (entity.isEmpty()) {
            throw new RuntimeException(Constants.NO_QUESTIONS_FOUND);
        }
        return entity.stream()
                .map(questionMapper::toResponse)
                .collect(Collectors.toList());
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
