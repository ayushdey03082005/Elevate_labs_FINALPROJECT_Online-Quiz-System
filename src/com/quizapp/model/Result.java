package com.quizapp.model;

import java.sql.Timestamp;

public class Result {
    private int id, userId, quizId, score, totalQuestions, correctAnswers, timeTakenSeconds;
    private Timestamp attemptedAt;
    private String quizTitle;

    public Result(int id, int userId, int quizId, String quizTitle, int score, int totalQuestions,
                   int correctAnswers, int timeTakenSeconds, Timestamp attemptedAt) {
        this.id = id;
        this.userId = userId;
        this.quizId = quizId;
        this.quizTitle = quizTitle;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.timeTakenSeconds = timeTakenSeconds;
        this.attemptedAt = attemptedAt;
    }

    public int getScore() { return score; }
    public int getTotalQuestions() { return totalQuestions; }
    public int getCorrectAnswers() { return correctAnswers; }
    public int getTimeTakenSeconds() { return timeTakenSeconds; }
    public Timestamp getAttemptedAt() { return attemptedAt; }
    public String getQuizTitle() { return quizTitle; }
}
