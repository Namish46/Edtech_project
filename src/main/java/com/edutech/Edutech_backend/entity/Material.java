package com.edutech.Edutech_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "materials")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Material{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String className;
    private String subjectName;
    private String displayName;
    private String filePath;
    @Column(nullable = false)
    private long size;
    private LocalDateTime uploadedAt;
}
