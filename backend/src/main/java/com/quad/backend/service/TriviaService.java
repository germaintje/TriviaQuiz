package com.quad.backend.service;

import com.quad.backend.model.Answer;
import com.quad.backend.model.Question;
import com.quad.backend.model.QuestionResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Service
public class TriviaService {

    @Value("${trivia.api.url}")
    private String triviaApiUrl;

    @Value("${trivia.api.amount}")
    private int questionAmount;

    private List<Question> currentQuestions = new ArrayList<>();
    private final RestTemplate restTemplate;

    public TriviaService() {
        this.restTemplate = new RestTemplate();
    }

    /**
     * Method to get the questions from the trivia API
     */
    public List<Question> getQuestions() {
        // Build URL with configuration
        String url = triviaApiUrl + "?amount=" + questionAmount;

        QuestionResponse response = restTemplate.getForObject(url, QuestionResponse.class);

        if (response == null || response.getResults() == null) {
            throw new RuntimeException("Failed to fetch questions from API");
        }

        currentQuestions = new ArrayList<>();

        for (QuestionResponse.TriviaQuestion triviaQ : response.getResults()) {
            List<String> allAnswers = new ArrayList<>();
            allAnswers.add(triviaQ.getCorrectAnswer());
            allAnswers.addAll(triviaQ.getIncorrectAnswers());

            Collections.shuffle(allAnswers);

            int correctIndex = allAnswers.indexOf(triviaQ.getCorrectAnswer());

            Question question = new Question(
                    triviaQ.getQuestion(),
                    allAnswers,
                    correctIndex
            );

            currentQuestions.add(question);
        }

        return currentQuestions;
    }

    /**
     * Method for checking your answers and returning your score
     */
    public Map<String, Object> checkAnswers(List<Answer> answers) {
        if (currentQuestions.isEmpty()) {
            throw new RuntimeException("No questions available. Call /questions first.");
        }

        int correctCount = 0;
        List<Map<String, Object>> results = new ArrayList<>();

        for (Answer answer : answers) {
            int questionIndex = answer.getQuestionIndex();
            int selectedAnswer = answer.getSelectedAnswer();

            if (questionIndex < 0 || questionIndex >= currentQuestions.size()) {
                continue;
            }

            Question question = currentQuestions.get(questionIndex);
            boolean isCorrect = question.getCorrectIndex() == selectedAnswer;

            if (isCorrect) {
                correctCount++;
            }

            Map<String, Object> result = new HashMap<>();
            result.put("questionIndex", questionIndex);
            result.put("correct", isCorrect);
            result.put("correctAnswer", question.getAnswers().get(question.getCorrectIndex()));
            result.put("selectedAnswer", question.getAnswers().get(selectedAnswer));

            results.add(result);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("score", correctCount);
        response.put("total", currentQuestions.size());
        response.put("results", results);

        return response;
    }

    /**
     * !!! Only for testing purpose !!!
     * ::@TODO
     */
    void setCurrentQuestions(List<Question> questions) {
        this.currentQuestions = questions;
    }

}
