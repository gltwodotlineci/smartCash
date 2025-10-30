package com.example.smartcashout.wallet.controller;

import java.util.*;
import com.example.smartcashout.wallet.model.Wallet;
import com.example.smartcashout.wallet.repository.WalletRepo;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/api/wallets")
public class WalletController {

    @Autowired
    private final WalletRepo walletRepo;

    public WalletController(WalletRepo walletRepo) {
        this.walletRepo = walletRepo;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Wallet> getWalletById(
            HttpSession session, @PathVariable UUID id) {
        Optional<Wallet> walletOpt = walletRepo.findById(id);
        if (walletOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        Wallet wallet = walletOpt.get();
        return ResponseEntity.ok(wallet);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Wallet>> getAllWallets() {
        List<Wallet> wallets = walletRepo.findAll();
        return ResponseEntity.ok(wallets);
    }

    @PostMapping("/create")
    public ResponseEntity<Wallet> createWallet(
            HttpSession session, @RequestBody Wallet walletData) {
        Wallet savedWallet = walletRepo.save(walletData);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedWallet);
    }
}
