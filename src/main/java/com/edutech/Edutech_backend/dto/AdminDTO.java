package com.edutech.Edutech_backend.dto;

import com.edutech.Edutech_backend.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminDTO {
    private Long id;
    private String email;
    private Role role;
    private LocalDateTime createdAt;
}
