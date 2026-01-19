package com.quad.backend.controller;

import com.quad.backend.model.Answer;
import com.quad.backend.model.Question;
import com.quad.backend.service.TriviaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TriviaController {

    @Autowired
    private TriviaService triviaService;

    /**
     * GET /api/questions
     * Get random trivia questions from the trivia api
     */
    @GetMapping("/questions")
    public ResponseEntity<List<Question>> getQuestions() {
        try {
            List<Question> questions = triviaService.getQuestions();
            return ResponseEntity.ok(questions);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * POST /api/checkanswers
     * Check the answers and return the score
     */
    @PostMapping("/checkanswers")
    public ResponseEntity<Map<String, Object>> checkAnswers(@RequestBody List<Answer> answers) {
        try {
            Map<String, Object> result = triviaService.checkAnswers(answers);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
