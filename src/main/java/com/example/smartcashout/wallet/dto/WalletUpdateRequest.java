package com.example.smartcashout.wallet.dto;
import java.util.*;
import jakarta.validation.constraints.*;


public class WalletUpdateRequest {
    @NotNull(message = "Wallet ID is required")
    private UUID walletId;

    @NotNull(message = "User ID is required")
    private UUID userId;

    @NotNull(message = "Currency is required")
    private String currency;

    @NotNull(message = "Amount is required")
    private Double amount;

    // Getters and setters
    public UUID getWalletId() { return walletId; }
    public void setWalletId(UUID walletId) { this.walletId = walletId; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

}

