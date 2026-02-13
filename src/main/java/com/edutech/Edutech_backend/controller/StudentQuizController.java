package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.entity.QuizQuestion;
import com.edutech.Edutech_backend.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student/quizzes")
@RequiredArgsConstructor
@PreAuthorize("hasRole('STUDENT')")
public class StudentQuizController {

    private final QuizService quizService;

    // Fetch all questions as a quiz
    @GetMapping
    public ResponseEntity<?> getAllQuestionsAsQuiz() {
        List<QuizQuestion> questions = quizService.getAllQuestions();

        // You can wrap it in a single quiz DTO if you like
        return ResponseEntity.ok(questions);
    }
}
