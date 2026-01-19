package com.quad.backend.service;

import com.quad.backend.model.Answer;
import com.quad.backend.model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TriviaServiceTest {

    private TriviaService triviaService;

    @BeforeEach
    void setUp() {
        triviaService = new TriviaService();
    }

    /**
     * This test checks if the user fills in all the correct answers.
     * After that the test will pass
     */
    @Test
    void testCheckAnswers_AllCorrect() {
        // Arrange
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("What is 2+2?", List.of("3", "4", "5"), 1));
        questions.add(new Question("What is the capital?", List.of("Amsterdam", "Utrecht", "Rotterdam"), 0));
        triviaService.setCurrentQuestions(questions);

        List<Answer> answers = new ArrayList<>();
        answers.add(new Answer(0, 1)); // Correct
        answers.add(new Answer(1, 0)); // Correct

        Map<String, Object> result = triviaService.checkAnswers(answers);

        assertEquals(2, result.get("score"));
        assertEquals(2, result.get("total"));
    }

    /**
     * This test pass if there are some questions are correct
     */
    @Test
    void testCheckAnswers_SomeCorrect() {
        // Arrange
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("Q1", List.of("A", "B", "C"), 0));
        questions.add(new Question("Q2", List.of("D", "E", "F"), 1));
        questions.add(new Question("Q3", List.of("1", "2", "3"), 2));
        triviaService.setCurrentQuestions(questions);

        List<Answer> answers = new ArrayList<>();
        answers.add(new Answer(0, 0)); // Correct
        answers.add(new Answer(1, 0)); // Wrong (correct is 1)
        answers.add(new Answer(2, 2)); // Correct

        Map<String, Object> result = triviaService.checkAnswers(answers);

        assertEquals(2, result.get("score"));
        assertEquals(3, result.get("total"));
    }

    /**
     * This test checks if the user fills in no correct answers and will pass if so.
     */
    @Test
    void testCheckAnswers_NoneCorrect() {
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("Q1", List.of("A", "B"), 0));
        questions.add(new Question("Q2", List.of("C", "D"), 1));
        triviaService.setCurrentQuestions(questions);

        List<Answer> answers = new ArrayList<>();
        answers.add(new Answer(0, 1)); // Wrong
        answers.add(new Answer(1, 0)); // Wrong

        Map<String, Object> result = triviaService.checkAnswers(answers);

        assertEquals(0, result.get("score"));
        assertEquals(2, result.get("total"));
    }

    /**
     * This test will pass if there are no questions
     */
    @Test
    void testCheckAnswers_EmptyQuestions() {
        List<Answer> answers = new ArrayList<>();
        answers.add(new Answer(0, 0));

        Exception exception = assertThrows(RuntimeException.class, () -> {
            triviaService.checkAnswers(answers);
        });

        assertEquals("No questions available. Call /questions first.", exception.getMessage());
    }

    /**
     * This test will pass if the question index doesnt exist or is invalid like -1
     */
    @Test
    void testCheckAnswers_InvalidQuestionIndex() {
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("Q1", List.of("A", "B"), 0));
        triviaService.setCurrentQuestions(questions);

        List<Answer> answers = new ArrayList<>();
        answers.add(new Answer(5, 0)); // Index 5 bestaat niet
        answers.add(new Answer(-1, 0)); // Negatieve index

        Map<String, Object> result = triviaService.checkAnswers(answers);

        assertEquals(0, result.get("score"));
        assertEquals(1, result.get("total"));
    }
}
