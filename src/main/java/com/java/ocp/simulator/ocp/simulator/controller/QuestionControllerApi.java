package com.java.ocp.simulator.ocp.simulator.controller;

public interface QuestionControllerApi {

    /**
     * Retrieves a question by its ID.
     *
     * @param id the ID of the question
     * @return the question with the specified ID
     */
    String getQuestionById(Long id);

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
