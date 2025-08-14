package com.java.ocp.simulator.ocp.simulator.controller;


import com.java.ocp.simulator.ocp.simulator.model.entity.Question;
import com.java.ocp.simulator.ocp.simulator.model.response.QuestionResponse;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Validated
@RequestMapping("/questions")
public interface QuestionControllerApi {

    /**
     * Retrieves a question by its ID.
     *
     * @param id the ID of the question
     * @return the question with the specified ID
     */
    @GetMapping("/{id}")
    QuestionResponse getQuestionById(@PathVariable("id") @NotNull Long id);
    /**
     * Retrieves all questions.
     *
     * @return a list of all questions
     */
    String getAllQuestions();

    /**
     * Adds a new question.
     *
     * @param question the question to add
     * @return the added question
     */
    String addQuestion(String question);

    /**
     * Updates an existing question.
     *
     * @param id       the ID of the question to update
     * @param question the updated question data
     * @return the updated question
     */
    String updateQuestion(Long id, String question);

    /**
     * Deletes a question by its ID.
     *
     * @param id the ID of the question to delete
     */
    void deleteQuestion(Long id);
}
