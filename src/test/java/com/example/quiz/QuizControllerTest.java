package com.example.quiz;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.web.server.ResponseStatusException;

class QuizControllerTest {
    @Test
    void startsAnswersAndCancelsAQuiz() {
        QuestionRepository repository = mock(QuestionRepository.class);
        when(repository.questions(1, "Addition")).thenReturn(List.of(new Question(1, "1 + 1", 2)));
        QuizController controller = new QuizController(repository);
        MockHttpSession session = new MockHttpSession();
        ExtendedModelMap model = new ExtendedModelMap();
        controller.home(session, model, null);
        String token = (String) model.get("token");

        assertThrows(ResponseStatusException.class, () -> controller.start(session, "wrong", 1, "Addition"));
        assertEquals("redirect:/?error", controller.start(session, token, 1, "Unknown"));
        assertEquals("redirect:/quiz", controller.start(session, token, 1, "Addition"));
        Quiz quiz = (Quiz) session.getAttribute("quiz");
        assertEquals("quiz", controller.quiz(session, new ExtendedModelMap(), null));
        assertEquals("redirect:/quiz?error", controller.answer(session, token, quiz.getQuestionToken(), "not a number"));
        assertEquals(0, quiz.getAnswered());
        assertEquals("redirect:/quiz", controller.answer(session, token, quiz.getQuestionToken(), "2"));
        assertEquals("result", controller.quiz(session, new ExtendedModelMap(), null));
        assertEquals(1, quiz.getScore());
        assertEquals("redirect:/", controller.cancel(session, token));
        assertEquals("redirect:/", controller.quiz(session, new ExtendedModelMap(), null));
    }
}
