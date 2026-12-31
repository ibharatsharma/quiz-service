package com.example.quiz;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class QuizTest {
    @Test
    void scoresEachQuestionOnceAndStopsAtTheEnd() {
        Quiz quiz = new Quiz(2, "Addition", List.of(
                new Question(1, "1 + 1", 2), new Question(2, "2 + 2", 4)));
        String first = quiz.getQuestionToken();

        assertTrue(quiz.answer(first, 2));
        assertFalse(quiz.answer(first, 2));
        assertEquals(1, quiz.getScore());
        assertEquals(1, quiz.getAnswered());
        assertEquals("2 + 2", quiz.getQuestionText());

        assertTrue(quiz.answer(quiz.getQuestionToken(), 3));
        assertTrue(quiz.isComplete());
        assertEquals(1, quiz.getScore());
        assertEquals(2, quiz.getAnswered());
        assertFalse(quiz.answer(quiz.getQuestionToken(), 4));
        assertTrue(quiz.getElapsedSeconds() >= 0);
    }

    @Test
    void rejectsEmptyQuestionLists() {
        assertThrows(IllegalArgumentException.class, () -> new Quiz(1, "Addition", List.of()));
    }
}
