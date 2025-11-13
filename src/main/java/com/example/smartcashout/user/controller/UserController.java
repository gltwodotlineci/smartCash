package com.example.smartcashout.user.controller;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.security.access.prepost.PreAuthorize;

import com.example.smartcashout.user.dto.UserDTO;
import com.example.smartcashout.user.dto.UserResponseDTO;
import com.example.smartcashout.user.model.User;
import com.example.smartcashout.user.repository.UserRepo;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;


@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private final UserRepo userRepo;

    public UserController(UserRepo userRepo) {
        this.userRepo = userRepo;
        // this.passwordEncoder = passwordEncoder;
    }

    // Logout endpoint
    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok("Logout successful");
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN') or #id == #authenticatedUser.id")
    public ResponseEntity<UserResponseDTO> getUserProfile(
            @PathVariable UUID id,
            @AuthenticationPrincipal User authenticatedUser) {
        User user = userRepo.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found"));
        if (user == null) {
            ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("User not logged in");
        }
        return ResponseEntity.ok(new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole()
                ));
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserDTO>> getAllUsers() {//List<User>
        List<UserDTO> users = userRepo.findAll().stream()
            .map(u -> {
                UserDTO dto = new UserDTO();
                dto.setId(u.getId());
                dto.setUsername(u.getUsername());
                dto.setEmail(u.getEmail());
                dto.setRole(u.getRole());
                dto.setPassword("");
                dto.setConfirmPassword("");
                return dto;
            })
            .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

}
