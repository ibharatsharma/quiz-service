package com.vijayasharma.quiz.services;

import com.vijayasharma.quiz.dao.QuestionRepository;
import com.vijayasharma.quiz.domain.Question;
import org.springframework.stereotype.Service;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public Question getQuestionById(Long id) {
        return questionRepository.findById(id)
                .orElseThrow();
    }

}
