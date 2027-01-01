package com.vijayasharma.quiz.dao;

import com.vijayasharma.quiz.domain.Subject;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface SubjectRepository extends ListCrudRepository<Subject, Integer> {
    List<Subject> findByGradeId(Integer gradeId);
}