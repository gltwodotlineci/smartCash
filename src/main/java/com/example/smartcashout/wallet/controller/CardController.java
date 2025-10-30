package com.example.smartcashout.wallet.controller;
import java.util.*;

import com.example.smartcashout.wallet.model.Card;
import com.example.smartcashout.wallet.repository.CardRepo;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/api/cards")
public class CardController {
    @Autowired
    private final CardRepo cardRepo;

    public CardController(CardRepo cardRepo) {
        this.cardRepo = cardRepo;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Card> getCardById(
            HttpSession session, @PathVariable UUID id) {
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
    public ResponseEntity<Card> createCard(@RequestBody Card card) {
        Card newCard = cardRepo.save(card);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCard);
    }
}
