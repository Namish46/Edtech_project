package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.entity.Material;
import com.edutech.Edutech_backend.entity.Subject;
import com.edutech.Edutech_backend.repository.MaterialRepository;
import com.edutech.Edutech_backend.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
@PreAuthorize("hasRole('STUDENT')")
public class StudentController {
    private final MaterialRepository materialRepository;
    private final SubjectRepository subjectRepository;
    @GetMapping("/subjects")
    public List<Subject> getSubjects(@RequestParam String className) {
        return subjectRepository.findByClassName(className);
    }
    @GetMapping("/materials")
    public List<Material> getMaterials(
            @RequestParam String className,
            @RequestParam String subjectName) {
        return materialRepository.findByClassNameAndSubjectName(className, subjectName);
    }
}

