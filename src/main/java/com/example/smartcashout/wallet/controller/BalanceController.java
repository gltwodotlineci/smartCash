package com.example.smartcashout.wallet.controller;

import java.util.*;
import com.example.smartcashout.wallet.model.Balance;
import com.example.smartcashout.wallet.model.Wallet;
import com.example.smartcashout.wallet.repository.BalanceRepo;
import com.example.smartcashout.wallet.dto.BalanceDTO;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/api/balances")
public class BalanceController {

    @Autowired
    private final BalanceRepo balanceRepo;

    public BalanceController(BalanceRepo balanceRepo) {
        this.balanceRepo = balanceRepo;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Balance> getBalanceById(
            HttpSession session, @PathVariable UUID id) {
        Optional<Balance> balanceOpt = balanceRepo.findById(id);
        if (balanceOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        Balance balance = balanceOpt.get();
        return ResponseEntity.ok(balance);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Balance>> getAllBalances() {
        List<Balance> balances = balanceRepo.findAll();
        return ResponseEntity.ok(balances);
    }

    @PostMapping("/create")
    public ResponseEntity<Balance> createBalance(
            @RequestBody BalanceDTO balance,
            HttpSession session) {
        Optional<Wallet> walletOpt = Optional.of(new Wallet());
        if (walletOpt.isEmpty()){
            ResponseEntity.badRequest().body("Wallet not found");
        }
        Balance newBalance = new Balance();
        newBalance.setCurrency(balance.getCurrency());
        newBalance.setAmount(balance.getAmount());
        newBalance.setWallet(walletOpt.get());
        balanceRepo.save(newBalance);
        return ResponseEntity.status(HttpStatus.CREATED).body(newBalance);
    }
}
