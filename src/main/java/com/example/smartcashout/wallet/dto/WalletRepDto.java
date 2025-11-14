package com.example.smartcashout.wallet.dto;

import com.example.smartcashout.user.model.User;

import java.util.*;


public class WalletRepDto {

    private UUID id;
    private UUID userId;
    private String username;

    public WalletRepDto(UUID id, UUID userId, String username) {
        this.id = id;
        this.userId = userId;
        this.username = username;
    }

    public UUID getId() { return this.id; }

    public UUID getUserId() { return this.userId; }

    public String getUsername() { return this.username; }

}
