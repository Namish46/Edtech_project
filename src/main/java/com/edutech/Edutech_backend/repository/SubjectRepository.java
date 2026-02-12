package com.edutech.Edutech_backend.repository;
import com.edutech.Edutech_backend.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SubjectRepository extends JpaRepository<Subject, Long>{
    List<Subject> findByClassName(String className);
}
