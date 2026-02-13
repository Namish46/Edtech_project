package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.dto.MaterialDTO;
import com.edutech.Edutech_backend.entity.Subject;
import com.edutech.Edutech_backend.service.MaterialService;
import com.edutech.Edutech_backend.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student/syllabus")
@RequiredArgsConstructor
@PreAuthorize("hasRole('STUDENT')")
public class StudentSyllabusController {

    private final MaterialService materialService;
    private final SubjectService subjectService;

    // Get all subjects for a class
    @GetMapping("/subjects")
    public List<Subject> getSubjects(@RequestParam String className) {
        return subjectService.getSubjectsByClass(className);
    }

    // Get all materials for a class and subject
    @GetMapping("/materials")
    public List<MaterialDTO> getMaterials(
            @RequestParam String className,
            @RequestParam String subjectName) {
        return materialService.getMaterialsByClass(className)
                .stream()
                .filter(m -> m.getSubjectName().equals(subjectName))
                .toList();
    }

}
