package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.entity.Role;
import com.edutech.Edutech_backend.entity.User;
import com.edutech.Edutech_backend.repository.UserRepository;
import com.edutech.Edutech_backend.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    //SIGNUP ROUTE
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user){
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.ADMIN);
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok("Admin created successfully with id: " + savedUser.getId());
    }

    //LOGIN ROUTE
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user){
        User existingUser = userRepository.findByEmail(user.getEmail())
                .orElse(null);
        if (existingUser == null) {
            return ResponseEntity.badRequest().body("User not found");
        }
        if (!passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            return ResponseEntity.badRequest().body("Invalid password");
        }
        String token = jwtService.generateToken(existingUser.getEmail(), existingUser.getRole().name());
        return ResponseEntity.ok(Map.of(
                "token", token,
                "email", existingUser.getEmail(),
                "role", existingUser.getRole().name()
        ));
    }
}
