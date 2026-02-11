package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.dto.AdminDTO;
import com.edutech.Edutech_backend.entity.Role;
import com.edutech.Edutech_backend.entity.User;
import com.edutech.Edutech_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admins")
public class AdminController{
    @Autowired
    private UserRepository userRepository;
    public AdminController(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }
    // GET ALL ADMINS
    @GetMapping
    public List<AdminDTO> getAllAdmins() {
        List<User> admins = userRepository.findByRole(Role.ADMIN);
        return admins.stream().map(user -> AdminDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .role(user.getRole())
                .build()).collect(Collectors.toList());
    }
    private final PasswordEncoder passwordEncoder;

    //ADD ADMIN ROUTE
    @PostMapping
    public ResponseEntity<?> addAdmin(@RequestBody Map<String, String> request){
        String email = request.get("email");
        String password = request.get("password");
        String confirmPassword = request.get("confirmPassword");
        if (email == null || password == null || confirmPassword == null) {
            return ResponseEntity.badRequest().body("All fields are required");
        }
        if (!password.equals(confirmPassword)){
            return ResponseEntity.badRequest().body("Passwords do not match");
        }
        if (userRepository.findByEmail(email).isPresent()){
            return ResponseEntity.badRequest().body("Email already exists");
        }
        User newAdmin = User.builder()
                .email(email)
                .password(passwordEncoder.encode(password))
                .role(Role.ADMIN)
                .build();
        userRepository.save(newAdmin);
        return ResponseEntity.ok("Admin created successfully with id: " + newAdmin.getId());
    }
    // DELETE /api/admins?adminId=2
    @DeleteMapping
    public ResponseEntity<?> deleteAdmin(@RequestParam("adminId") Long id) {
        return userRepository.findById(id)
                .map(admin -> {
                    if (admin.getRole() != Role.ADMIN) {
                        return ResponseEntity.badRequest().body("Cannot delete non-admin user");
                    }
                    userRepository.delete(admin);
                    return ResponseEntity.ok("Admin deleted successfully");
                })
                .orElse(ResponseEntity.notFound().build());
    }


}
