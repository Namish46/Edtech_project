package com.edutech.Edutech_backend.repository;

import com.edutech.Edutech_backend.entity.Option;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OptionRepository extends JpaRepository<Option, Long> {
    List<Option> findByQuizId(Long quizId);
}
