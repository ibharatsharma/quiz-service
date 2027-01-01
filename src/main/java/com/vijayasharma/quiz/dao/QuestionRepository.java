package com.vijayasharma.quiz.dao;

import com.vijayasharma.quiz.domain.Question;
import org.springframework.data.repository.CrudRepository;

public interface QuestionRepository extends CrudRepository<Question, Long> {
}
