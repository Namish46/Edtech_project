package com.edutech.Edutech_backend.service;

import com.edutech.Edutech_backend.entity.Subject;
import com.edutech.Edutech_backend.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectService {
    private final SubjectRepository subjectRepository;
    public Subject addSubject(String className, String subjectName) {
        Subject subject = Subject.builder()
                .className(className)
                .name(subjectName)
                .build();
        return subjectRepository.save(subject);
    }
    public List<Subject> getSubjectsByClass(String className) {
        return subjectRepository.findByClassName(className);
    }

}
