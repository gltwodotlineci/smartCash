package com.example.smartcashout.wallet.security;

import com.example.smartcashout.user.model.User;
import com.example.smartcashout.wallet.repository.CardRepo;

import java.util.UUID;
import org.springframework.stereotype.Component;


@Component("cardSecurity")
public class CardSecurity {
    private final CardRepo cardRepo;

    public CardSecurity(CardRepo cardRepo) {
        this.cardRepo = cardRepo;
    }

    public boolean isCardOwner(UUID cardId, User authenticatedUser) {
        return cardRepo.findById(cardId).map(card -> card.getOwner().getId().equals(authenticatedUser.getId())).orElse(false);
    }
}
