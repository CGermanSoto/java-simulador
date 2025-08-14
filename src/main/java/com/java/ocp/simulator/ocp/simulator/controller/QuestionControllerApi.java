package com.java.ocp.simulator.ocp.simulator.controller;


import com.java.ocp.simulator.ocp.simulator.model.request.QuestionRequest;
import com.java.ocp.simulator.ocp.simulator.model.response.QuestionResponse;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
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
    @GetMapping("/all")
    List<QuestionResponse> getAllQuestions();

    /**
     * Adds a new question.
     *
     * @param questionRequest the question to add
     * @return the added question
     */
    @PostMapping("/add")
    Void addQuestion(@RequestBody QuestionRequest questionRequest);

    /**
     * Updates an existing question.
     *
     * @param id       the ID of the question to update
     * @param questionRequest the updated question data
     * @return the updated question
     */
    @PutMapping("/{id}")
    Void updateQuestion(@PathVariable("id")Long id, @RequestBody QuestionRequest questionRequest);

    /**
     * Deletes a question by its ID.
     *
     * @param id the ID of the question to delete
     */
    @DeleteMapping("/{id}")
    void deleteQuestion(@PathVariable("id") Long id);
}
