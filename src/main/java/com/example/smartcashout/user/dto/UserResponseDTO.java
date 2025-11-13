package com.example.smartcashout.user.dto;

import java.util.UUID;

import com.example.smartcashout.user.model.User.UserRole;


public class UserResponseDTO {

    private UUID id;
    private String username;
    private String email;
    private UserRole role;

    // Default constructor (needed for Jackson)
    public UserResponseDTO() {
    }

    // Constructor with all fields
    public UserResponseDTO(UUID id, String username, String email, UserRole role) {
        this.username = username;
        this.email = email;
        this.role = role;
        this.id = id;
    }

    // Getters

    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public UserRole getRole() {
        return role;
    }

    // Setters
    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}

