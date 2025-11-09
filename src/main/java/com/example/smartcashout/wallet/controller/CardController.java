package com.example.smartcashout.wallet.controller;
import java.util.*;

import com.example.smartcashout.wallet.model.Card;
import com.example.smartcashout.wallet.repository.CardRepo;
import com.example.smartcashout.user.repository.UserRepo;
import com.example.smartcashout.user.model.User;
import com.example.smartcashout.wallet.dto.CardDTO;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/api/cards")
public class CardController {
    @Autowired
    private final CardRepo cardRepo;
    private final UserRepo userRepo;

    public CardController(CardRepo cardRepo, UserRepo userRepo) {
        this.cardRepo = cardRepo;
        this.userRepo = userRepo;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN') or @balanceSecurity.isCardOwner(#id, #authenticatedUser)")
    public ResponseEntity<Card> getCardById(
            @PathVariable UUID id) {
        Optional<Card> cardOpt = cardRepo.findById(id);
        if (cardOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        return ResponseEntity.ok(cardOpt.get());
    }

    @GetMapping("/all")
    public ResponseEntity<List<Card>> getAllCards() {
        List<Card> cards = cardRepo.findAll();
        return ResponseEntity.ok(cards);
    }

    @PostMapping("/create")
    public ResponseEntity<Card> createCard(
            @RequestBody CardDTO card,
            HttpSession session) {
        Optional<User> userOpt = userRepo.findById(card.getOwnerId());
        if (userOpt.isEmpty()){
            ResponseEntity.badRequest().body("User not found");
        }
        Card newCard = new Card();
        newCard.setTagId(card.getTagId());
        newCard.setOwner(userOpt.get());
        cardRepo.save(newCard);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCard);
    }
}
