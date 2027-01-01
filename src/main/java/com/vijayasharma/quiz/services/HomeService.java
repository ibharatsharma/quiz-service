package com.vijayasharma.quiz.services;

import com.vijayasharma.quiz.dao.GradeRepository;
import com.vijayasharma.quiz.domain.Grade;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomeService {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(HomeService.class);
    private final GradeRepository gradeRepository;

    public HomeService(GradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
    }

    public List<Grade> getAllGrades(){
        logger.info("Fetching all grades");
        return gradeRepository.findAll();
    }
}
