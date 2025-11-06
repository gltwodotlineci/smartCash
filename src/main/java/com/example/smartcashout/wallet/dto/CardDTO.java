package com.example.smartcashout.wallet.dto;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;

public class CardDTO {
    @NotBlank(message = "Confirm password is required")
    private String tagId;

    @NotBlank(message = "Confirm password is required")
    private BigDecimal amount;

    @NotBlank(message = "The owner (user) id is required")
    private UUID ownerId;

    public String getTagId() {
        return this.tagId;
    }

    public UUID getOwnerId() {
        return this.ownerId;
    }

    public void setTagId(String tagId) {
        this.tagId = tagId;
    }

}
