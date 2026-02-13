package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.entity.Role;
import com.edutech.Edutech_backend.entity.User;
import com.edutech.Edutech_backend.repository.UserRepository;
import com.edutech.Edutech_backend.security.JwtService;
import com.edutech.Edutech_backend.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final EmailService emailService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.ADMIN);
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok("Admin created successfully with id: " + savedUser.getId());
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String password = request.get("password");
        String role = request.get("role");

        if (email == null || password == null || role == null) {
            return ResponseEntity.badRequest().body("Email, password, and role are required");
        }

        User existingUser = userRepository.findByEmail(email).orElse(null);
        if (existingUser == null)
            return ResponseEntity.badRequest().body("User not found");

        if (!existingUser.getRole().name().equalsIgnoreCase(role)) {
            return ResponseEntity.status(403).body("Access denied for this role");
        }

        if (!passwordEncoder.matches(password, existingUser.getPassword())) {
            return ResponseEntity.badRequest().body("Invalid password");
        }

        String token = jwtService.generateToken(existingUser.getEmail(), existingUser.getRole().name());
        return ResponseEntity.ok(Map.of(
                "token", token,
                "email", existingUser.getEmail(),
                "role", existingUser.getRole().name()
        ));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String role = request.get("role");

        if (email == null || role == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email and role are required"));
        }

        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null || !user.getRole().name().equalsIgnoreCase(role)) {
            return ResponseEntity.status(404).body(Map.of("message", "User not found"));
        }

        String token = jwtService.generatePasswordResetToken(user);
        String resetLink = "http://localhost:3001/reset-password?token=" + token;
        emailService.sendEmail(user.getEmail(), "Password Reset", "Click here to reset your password: " + resetLink);

        return ResponseEntity.ok(Map.of("message", "Password reset link sent to email"));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        String newPassword = request.get("newPassword");

        if (token == null || newPassword == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Token and new password are required"));
        }

        if (!jwtService.validateToken(token)) {
            return ResponseEntity.status(400).body(Map.of("message", "Invalid or expired token"));
        }

        String email = jwtService.extractUsername(token);
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            return ResponseEntity.status(404).body(Map.of("message", "User not found"));
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        return ResponseEntity.ok(Map.of("message", "Password reset successfully"));
    }
}
