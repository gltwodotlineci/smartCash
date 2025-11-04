package com.example.smartcashout.user.controller;

import java.util.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.smartcashout.user.dto.LoginDTO;
import com.example.smartcashout.user.dto.UserDTO;
import com.example.smartcashout.user.model.User;
import com.example.smartcashout.user.repository.UserRepo;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private PasswordEncoder passwordEncoder;    
    private final UserRepo userRepo;

    public UserController(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    // Logout endpoint
    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok("Logout successful");
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserProfile(
            HttpSession session, @PathVariable UUID id) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                             .body("User not logged in");
        }
        return userRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers() {
    // public ResponseEntity<List<String>> getAllUsers(@RequestBody String oneData) {
        System.out.println("********()************************");        
        List<User> users = userRepo.findAll();
        return ResponseEntity.ok(users);
    }

}
