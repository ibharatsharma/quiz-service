package com.vijayasharma.quiz.controllers;

import com.vijayasharma.quiz.services.HomeService;
import org.slf4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HomeController {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(HomeController.class);
    private final HomeService homeService;

    public HomeController(HomeService homeService) {
        this.homeService = homeService;
    }

    @GetMapping
    public String home(Model model) {
        logger.info("Accessing home page");
        var grades = homeService.getAllGrades();
        logger.info("Retrieved grades: {}", grades);
        model.addAttribute("grades", grades);
        return "home";
    }
}