package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.entity.Subject;
import com.edutech.Edutech_backend.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/syllabus")
@RequiredArgsConstructor
public class SyllabusController {

    private final SubjectRepository subjectRepository;

    // Get all subjects for a class
    @GetMapping("/subjects")
    public List<Subject> getSubjectsByClass(@RequestParam String className) {
        return subjectRepository.findByClassName(className);
    }
}
