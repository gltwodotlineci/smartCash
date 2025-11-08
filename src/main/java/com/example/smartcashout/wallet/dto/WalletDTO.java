package com.example.smartcashout.wallet.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.*;


public class WalletDTO {

    @NotBlank(message = "The User id is required")
    private UUID userId;

    @NotBlank(message = "The wallet id is required")
    private UUID id;

    private UUID balanceId;

    public UUID getUserId() {
        return this.userId;
    }

    public UUID getId() {
        return this.id;
    }

    public UUID getBalanceId() {
        return this.balanceId;
    }
}
