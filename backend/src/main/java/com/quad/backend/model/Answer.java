package com.quad.backend.model;

public class Answer {
    private int questionIndex;
    private int selectedAnswer;

    public Answer() {
    }

    public Answer(int questionIndex, int selectedAnswer) {
        this.questionIndex = questionIndex;
        this.selectedAnswer = selectedAnswer;
    }

    public int getQuestionIndex() {
        return questionIndex;
    }

    public void setQuestionIndex(int questionIndex) {
        this.questionIndex = questionIndex;
    }

    public int getSelectedAnswer() {
        return selectedAnswer;
    }

    public void setSelectedAnswer(int selectedAnswer) {
        this.selectedAnswer = selectedAnswer;
    }
}
