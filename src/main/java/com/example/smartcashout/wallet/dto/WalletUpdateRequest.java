package com.example.smartcashout.wallet.dto;
import java.math.BigDecimal;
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
    private BigDecimal amount;

    // Getters and setters
    public UUID getWalletId() { return walletId; }
    public UUID getUserId() { return userId; }
    public String getCurrency() { return currency; }
    public BigDecimal getAmount() { return amount; }

    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setCurrency(String currency) { this.currency = currency; }

}

