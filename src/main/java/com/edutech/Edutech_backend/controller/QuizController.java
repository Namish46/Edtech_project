package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.entity.QuizQuestion;
import com.edutech.Edutech_backend.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/quiz")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    // Admin adds a question
    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> addQuiz(@RequestBody QuizQuestion question) {
        QuizQuestion saved = quizService.addQuestion(question);
        return ResponseEntity.ok(saved);
    }

    // Admin or student fetches all questions
    @GetMapping("/all")
    public ResponseEntity<List<QuizQuestion>> getAllQuestions() {
        List<QuizQuestion> questions = quizService.getAllQuestions();
        return ResponseEntity.ok(questions);
    }
}
