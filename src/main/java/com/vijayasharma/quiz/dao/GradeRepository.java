package com.vijayasharma.quiz.dao;

import com.vijayasharma.quiz.domain.Grade;
import org.springframework.data.repository.ListCrudRepository;

public interface GradeRepository extends ListCrudRepository<Grade, Integer>{
}
