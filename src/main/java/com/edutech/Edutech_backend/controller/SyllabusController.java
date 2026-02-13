package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.dto.MaterialDTO;
import com.edutech.Edutech_backend.entity.Material;
import com.edutech.Edutech_backend.entity.Subject;
import com.edutech.Edutech_backend.service.MaterialService;
import com.edutech.Edutech_backend.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/api/admin/syllabus")
@RequiredArgsConstructor
public class SyllabusController{
    private final MaterialService materialService;
    private final SubjectService subjectService;

    // Get all subjects for a class
    @GetMapping("/subjects")
    public List<Subject> getSubjectsByClass(@RequestParam String className) {
        return subjectService.getSubjectsByClass(className);
    }

    // Add Subject API
    @PostMapping("/subjects")
    public ResponseEntity<?> addSubject(@RequestParam String className,
                                        @RequestParam String subjectName) {
        Subject subject = subjectService.addSubject(className, subjectName);
        return ResponseEntity.ok(subject);
    }
    // Get materials for a class and subject
    @GetMapping("/materials")
    public ResponseEntity<List<MaterialDTO>> getMaterialsByClass(@RequestParam String className) {
        List<MaterialDTO> materials = materialService.getMaterialsByClass(className);
        return ResponseEntity.ok(materials);
    }

    @PostMapping("/materials/upload")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> uploadMaterial(
            @RequestParam String className,
            @RequestParam String subjectName,
            @RequestParam("file") MultipartFile file) {

        Material material = materialService.uploadMaterial(className, subjectName, file);
        return ResponseEntity.ok(material);
    }
    // Delete material by ID
    @DeleteMapping("/materials/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteMaterial(@RequestParam Long id) {
        materialService.deleteMaterial(id);
        return ResponseEntity.ok("Material deleted successfully");
    }
    @DeleteMapping("/materials/delete-by-name")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteMaterialByName(
            @RequestParam String className,
            @RequestParam String subjectName,
            @RequestParam String fileName) {

        materialService.deleteMaterialByName(className, subjectName, fileName);
        return ResponseEntity.ok("  Material deleted successfully (by name)");
    }

    @PutMapping("/materials/update")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateMaterialDisplayName(
            @RequestParam Long id,
            @RequestParam String displayName) {
        Material updatedMaterial = materialService.updateMaterialDisplayName(id, displayName);
        return ResponseEntity.ok(updatedMaterial);
    }
    // Search materials by file name
    @GetMapping("/materials/search")
    @PreAuthorize("hasRole('ADMIN')")
    public List<MaterialDTO> searchMaterials(@RequestParam String fileName) {
        return materialService.searchMaterialsByFileName(fileName);
    }


}
