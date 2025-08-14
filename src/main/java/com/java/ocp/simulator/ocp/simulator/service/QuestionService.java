package com.java.ocp.simulator.ocp.simulator.service;

import com.java.ocp.simulator.ocp.simulator.mapper.QuestionMapper;
import com.java.ocp.simulator.ocp.simulator.model.entity.Question;
import com.java.ocp.simulator.ocp.simulator.model.request.QuestionRequest;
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
    public QuestionResponse addQuestion(QuestionRequest question) {
        Question entity = questionMapper.toEntity(question);
        Question savedEntity = questionRepository.save(entity);
        return questionMapper.toResponse(savedEntity);
    }

    // Example method to update an existing question
    public QuestionResponse updateQuestion(QuestionRequest question) {
        Question entity = questionMapper.toEntity(question);
        if (entity.getIdQuestion() == null) {
            throw new RuntimeException(Constants.QUESTION_ID_MISSING);
        }
        Question existingEntity = questionRepository.findById(entity.getIdQuestion())
                .orElseThrow(() -> new RuntimeException(Constants.NO_QUESTIONS_FOUND + entity.getIdQuestion()));
        existingEntity.setText(entity.getText());
        existingEntity.setCode(entity.getCode());
        existingEntity.setCorrectAnswer(entity.getCorrectAnswer());
        Question updatedEntity = questionRepository.save(existingEntity);
        return questionMapper.toResponse(updatedEntity);
    }

    // Example method to delete a question by ID
    public void deleteQuestion(Long id) {
        questionRepository.deleteById(id);
    }
}
