package com.vijayasharma.quiz.controllers;

import com.vijayasharma.quiz.domain.Question;
import com.vijayasharma.quiz.services.QuestionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/questions/{id}")
    public String getQuestion(
            @PathVariable Long id,
            Model model
    ) {
        Question question = questionService.getQuestionById(id);

        model.addAttribute("question", question);

        return "question";
    }
}