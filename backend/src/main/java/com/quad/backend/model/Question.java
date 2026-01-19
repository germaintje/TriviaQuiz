package com.quad.backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.List;

public class Question {
    private String question;
    private List<String> answers;

    @JsonIgnore
    private int correctIndex;

    public Question() {
    }

    public Question(String question, List<String> answers, int correctIndex) {
        this.question = question;
        this.answers = answers;
        this.correctIndex = correctIndex;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<String> getAnswers() {
        return answers;
    }

    public void setAnswers(List<String> answers) {
        this.answers = answers;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public void setCorrectIndex(int correctIndex) {
        this.correctIndex = correctIndex;
    }
}
