package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.dto.QuizRequest;
import com.edutech.Edutech_backend.entity.Quiz;
import com.edutech.Edutech_backend.service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/quizzes")
@CrossOrigin
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping
    public Quiz createQuiz(@RequestBody QuizRequest request) {
        return quizService.createQuiz(request);
    }

    @GetMapping("/class/{className}")
    public List<Quiz> getByClass(@PathVariable String className) {
        return quizService.getByClass(className);
    }

    @DeleteMapping("/{id}")
    public void deleteQuiz(@PathVariable Long id) {
        quizService.deleteQuiz(id);
    }
}
