package com.example.quiz;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class Quiz {
    private final int grade;
    private final String subject;
    private final List<Question> questions;
    private final Instant started = Instant.now();
    private Instant finished;
    private int answered;
    private int score;
    private String questionToken = UUID.randomUUID().toString();

    public Quiz(int grade, String subject, List<Question> questions) {
        if (questions.isEmpty()) {
            throw new IllegalArgumentException("A quiz needs at least one question");
        }
        this.grade = grade;
        this.subject = subject;
        this.questions = List.copyOf(questions);
    }

    public synchronized boolean answer(String token, int answer) {
        if (isComplete() || !questionToken.equals(token)) {
            return false;
        }
        if (questions.get(answered).answer() == answer) {
            score++;
        }
        answered++;
        questionToken = UUID.randomUUID().toString();
        if (isComplete()) {
            finished = Instant.now();
        }
        return true;
    }

    public int getGrade() { return grade; }
    public String getSubject() { return subject; }
    public int getTotal() { return questions.size(); }
    public synchronized int getAnswered() { return answered; }
    public synchronized int getScore() { return score; }
    public synchronized boolean isComplete() { return answered == questions.size(); }
    public synchronized String getQuestionText() { return isComplete() ? "" : questions.get(answered).text(); }
    public synchronized String getQuestionToken() { return questionToken; }
    public synchronized long getElapsedSeconds() {
        return Math.max(0, Duration.between(started, finished == null ? Instant.now() : finished).getSeconds());
    }
}
