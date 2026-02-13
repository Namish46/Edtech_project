package com.edutech.Edutech_backend.repository;

import com.edutech.Edutech_backend.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByClassName(String className);
}
