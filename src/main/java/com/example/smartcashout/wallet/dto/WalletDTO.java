package com.example.smartcashout.wallet.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.*;

import com.example.smartcashout.wallet.model.Wallet;

public class WalletDTO {

    @NotBlank(message = "The User id is required")
    private UUID userId;

    public UUID getUserId() {
        return this.userId;
    }
    
}
