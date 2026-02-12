package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.dto.StudentRequest;
import com.edutech.Edutech_backend.entity.Role;
import com.edutech.Edutech_backend.entity.User;
import com.edutech.Edutech_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/admin/students") // Admin path
@RequiredArgsConstructor
public class StudentOnboardingController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Add Student API
    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> addStudent(@RequestBody StudentRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        User student = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.STUDENT)
                .className(request.getClassName())
                .schoolName(request.getSchoolName())
                .createdAt(LocalDateTime.now())
                .build();
        userRepository.save(student);
        return ResponseEntity.ok("Student onboarded successfully");
    }
    //GET ALL STUDENTS
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<User> getAllStudents() {
        return userRepository.findByRole(Role.STUDENT);
    }
    // DELETE Student by ID
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        return userRepository.findById(id).map(student -> {
            if (student.getRole() != Role.STUDENT) {
                return ResponseEntity.badRequest().body("Cannot delete non-student user");
            }
            userRepository.delete(student);
            return ResponseEntity.ok("Student deleted successfully");
        }).orElse(ResponseEntity.notFound().build());
    }
    // Search student by name
    @GetMapping("/search")
    @PreAuthorize("hasRole('ADMIN')")
    public List<User> searchStudents(@RequestParam String name) {
        return userRepository.findByRoleAndFullNameContainingIgnoreCase(Role.STUDENT, name);
    }
}
