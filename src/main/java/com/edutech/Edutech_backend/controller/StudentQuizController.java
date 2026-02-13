package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.entity.Quiz;
import com.edutech.Edutech_backend.service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student/quizzes")
@CrossOrigin
public class StudentQuizController {

    private final QuizService quizService;

    public StudentQuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // Get all quizzes
    @GetMapping
    public List<Quiz> getAllQuizzes() {
        return quizService.getAllQuizzes();
    }

    // Get quizzes by class
    @GetMapping("/class/{className}")
    public List<Quiz> getByClass(@PathVariable String className) {
        return quizService.getByClass(className);
    }
}
