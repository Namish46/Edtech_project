package com.edutech.Edutech_backend.service;

import com.edutech.Edutech_backend.entity.QuizQuestion;
import com.edutech.Edutech_backend.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizQuestion addQuestion(QuizQuestion question) {
        return quizRepository.save(question);
    }

    public List<QuizQuestion> getAllQuestions() {
        return quizRepository.findAll();
    }
}
