package com.example.quiz;

import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class QuizController {
    private final QuestionRepository questions;

    public QuizController(QuestionRepository questions) {
        this.questions = questions;
    }

    @GetMapping("/")
    public String home(HttpSession session, Model model, @RequestParam(required = false) String error) {
        model.addAttribute("grades", questions.grades());
        model.addAttribute("subjects", questions.subjects());
        model.addAttribute("token", token(session));
        model.addAttribute("error", error != null);
        return "index";
    }

    @PostMapping("/quiz/start")
    public String start(HttpSession session, @RequestParam String token, @RequestParam int grade,
                        @RequestParam String subject) {
        checkToken(session, token);
        List<Question> selected = questions.questions(grade, subject);
        if (selected.isEmpty()) {
            return "redirect:/?error";
        }
        session.setAttribute("quiz", new Quiz(grade, subject, selected));
        return "redirect:/quiz";
    }

    @GetMapping("/quiz")
    public String quiz(HttpSession session, Model model, @RequestParam(required = false) String error) {
        Quiz quiz = (Quiz) session.getAttribute("quiz");
        if (quiz == null) {
            return "redirect:/";
        }
        model.addAttribute("quiz", quiz);
        model.addAttribute("token", token(session));
        model.addAttribute("error", error != null);
        return quiz.isComplete() ? "result" : "quiz";
    }

    @PostMapping("/quiz/answer")
    public String answer(HttpSession session, @RequestParam String token, @RequestParam String questionToken,
                         @RequestParam String answer) {
        checkToken(session, token);
        Quiz quiz = (Quiz) session.getAttribute("quiz");
        if (quiz == null) {
            return "redirect:/";
        }
        try {
            quiz.answer(questionToken, Integer.parseInt(answer.trim()));
        } catch (NumberFormatException ex) {
            return "redirect:/quiz?error";
        }
        return "redirect:/quiz";
    }

    @PostMapping("/quiz/cancel")
    public String cancel(HttpSession session, @RequestParam String token) {
        checkToken(session, token);
        session.removeAttribute("quiz");
        return "redirect:/";
    }

    private String token(HttpSession session) {
        String token = (String) session.getAttribute("token");
        if (token == null) {
            token = UUID.randomUUID().toString();
            session.setAttribute("token", token);
        }
        return token;
    }

    private void checkToken(HttpSession session, String token) {
        if (!token.equals(session.getAttribute("token"))) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }
}
