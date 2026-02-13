package com.edutech.Edutech_backend.service;


import com.edutech.Edutech_backend.dto.OptionRequest;
import com.edutech.Edutech_backend.dto.QuizRequest;
import com.edutech.Edutech_backend.entity.Option;
import com.edutech.Edutech_backend.entity.Quiz;
import com.edutech.Edutech_backend.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public Quiz createQuiz(QuizRequest request) {

        Quiz quiz = new Quiz();
        quiz.setTitle(request.getTitle());
        quiz.setClassName(request.getClassName());

        List<Option> optionList = new ArrayList<>();

        for (OptionRequest or : request.getOptions()) {
            Option option = new Option();
            option.setQuestionNumber(or.getQuestionNumber());
            option.setQuestionText(or.getQuestionText());
            option.setOptionText(or.getOptionText());
            option.setCorrect(or.isCorrect());
            option.setQuiz(quiz);
            optionList.add(option);
        }

        quiz.setOptions(optionList);

        return quizRepository.save(quiz);
    }

    public List<Quiz> getByClass(String className) {
        return quizRepository.findByClassName(className);
    }

    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }
    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

}
