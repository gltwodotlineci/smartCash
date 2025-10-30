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

    // Login endpoint
    @PostMapping("/login")
    public ResponseEntity<String> login(
            @Valid @RequestBody LoginDTO loginData,
            HttpSession session) {
        Optional<User> userOpt = userRepo.findByEmail(loginData.getEmail());

        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
        }

        User user = userOpt.get();

        if (!passwordEncoder.matches(loginData.getPassword(), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
        }

        // store user in session
        session.setAttribute("user", user);
        return ResponseEntity.ok("Login successful");
    }

    // Logout endpoint
    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpSession session) {
        session.invalidate(); // removes all session attributes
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
        List<User> users = userRepo.findAll();
        return ResponseEntity.ok(users);
    }


    @PostMapping("/create")
    public ResponseEntity<User> createUser(
            @Valid @RequestBody UserDTO userDTO,
            @RequestBody User user) {
        if (userRepo.existsByEmail(user.getEmail()) || userRepo.existsByUsername(user.getUsername())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
        }
        User newUser = new User();
        newUser.setUsername(userDTO.getUsername());
        newUser.setEmail(userDTO.getEmail());
        newUser.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        newUser.setRole(userDTO.getRole());
        User savedUser = userRepo.save(newUser);
        return ResponseEntity.ok(savedUser);
    }
}
