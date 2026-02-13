package com.edutech.Edutech_backend.service;

import com.edutech.Edutech_backend.dto.MaterialDTO;
import com.edutech.Edutech_backend.entity.Material;
import com.edutech.Edutech_backend.repository.MaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MaterialService {

    private final MaterialRepository materialRepository;

    @Value("${file.upload-dir}") // define in application.properties
    private String uploadDir;

    // Get all materials for a class
    public List<MaterialDTO> getMaterialsByClass(String className) {
        return materialRepository.findByClassName(className)
                .stream()
                .map(material -> new MaterialDTO(
                        material.getId(),
                        material.getSubjectName(),
                        material.getDisplayName(),
                        material.getSize(),
                        material.getFilePath()
                ))
                .collect(Collectors.toList());
    }

    // Upload material
    public Material uploadMaterial(String className, String subjectName, MultipartFile file) {
        try {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            File dest = new File(uploadDir + File.separator + fileName);
            dest.getParentFile().mkdirs();
            file.transferTo(dest);

            Material material = Material.builder()
                    .className(className)
                    .subjectName(subjectName)
                    .displayName(file.getOriginalFilename())
                    .filePath(dest.getAbsolutePath())
                    .size(file.getSize())
                    .uploadedAt(LocalDateTime.now())
                    .build();

            return materialRepository.save(material);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file: " + e.getMessage());
        }
    }
    public void deleteMaterial(Long id) {
        Material material = materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material not found with id: " + id));
        // Delete the file from disk
        File file = new File(material.getFilePath());
        if (file.exists()) {
            file.delete();
        }
        materialRepository.delete(material);
    }
    // Edit material display name
    public Material updateMaterialDisplayName(Long id, String newDisplayName) {
        Material material = materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material not found with id: " + id));

        material.setDisplayName(newDisplayName);
        return materialRepository.save(material);
    }

    public List<MaterialDTO> searchMaterialsByFileName(String fileName) {
        return materialRepository.findByDisplayNameContainingIgnoreCase(fileName)
                .stream()
                .map(material -> new MaterialDTO(
                        material.getId(),
                        material.getSubjectName(),
                        material.getDisplayName(),
                        material.getSize(),
                        material.getFilePath()
                ))
                .collect(Collectors.toList());
    }
    public void deleteMaterialByName(String className, String subjectName, String displayName) {

        Material material = materialRepository
                .findByClassNameAndSubjectNameAndDisplayName(className, subjectName, displayName)
                .orElseThrow(() -> new RuntimeException("Material not found"));

        File file = new File(material.getFilePath());
        if (file.exists()) {
            file.delete();
        }

        materialRepository.delete(material);
    }



}
