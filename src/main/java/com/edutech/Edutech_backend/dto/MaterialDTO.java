package com.edutech.Edutech_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MaterialDTO {
    private Long id;
    private String subjectName;
    private String displayName;
    private Long size;
    private String filePath;
}
