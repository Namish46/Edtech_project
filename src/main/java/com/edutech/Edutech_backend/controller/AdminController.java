package com.edutech.Edutech_backend.controller;

import com.edutech.Edutech_backend.dto.AdminDTO;
import com.edutech.Edutech_backend.entity.Role;
import com.edutech.Edutech_backend.entity.User;
import com.edutech.Edutech_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admins")
public class AdminController{
    @Autowired
    private UserRepository userRepository;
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
}
