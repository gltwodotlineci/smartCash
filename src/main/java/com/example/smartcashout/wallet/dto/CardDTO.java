package com.example.smartcashout.wallet.dto;

import java.util.UUID;
import jakarta.validation.constraints.NotBlank;

public class CardDTO {

    private UUID id;

    @NotBlank(message = "Tag id is required")
    private String tagId;

    @NotBlank(message = "Tag id is required")
        private UUID ownerId;

    private String cardNumber;

    public UUID getId() {
        return this.id;
    }

    public String getTagId() {
        return this.tagId;
    }

    public UUID getOwnerId() {
        return this.ownerId;
    }

    public String getCardNumber() {
        return this.cardNumber;
    }

    public void setTagId(String tagId) {
        this.tagId = tagId;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
}
