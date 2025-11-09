package com.example.smartcashout.wallet.dto;

import java.math.BigDecimal;
import java.util.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class BalanceDTO {

    // @NotBlank(message = "The wallet id is required")
    // private UUID walletId;
    private UUID id;
    @NotBlank(message = "The currency is required")
    @Size(min = 1, max = 3, message = "Currency must be between 1 and  characters")
    private String currency;

    @NotBlank(message = "The amount cant be blank")
    private BigDecimal amount;

    // public UUID getWalletId() {
    //     return this.walletId;
    // }
    public UUID getId() {
        return this.id;
    }

    public String getCurrency() {
        return this.currency;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
