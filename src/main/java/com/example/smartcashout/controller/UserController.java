package com.example.smartcashout.controller;

import java.util.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.smartcashout.model.User;
import com.example.smartcashout.repository.UserRepo;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;


@Controller
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private PasswordEncoder passwordEncoder;    
    private final UserRepo userRepo;

    public UserController(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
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
        List<User> users = userRepo.findAll();
        return ResponseEntity.ok(users);
    }


    @PostMapping("/create")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        if (userRepo.existsByEmail(user.getEmail()) || userRepo.existsByUsername(user.getUsername())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User newUser = userRepo.save(user);
        return ResponseEntity.ok(newUser);
    }
}
