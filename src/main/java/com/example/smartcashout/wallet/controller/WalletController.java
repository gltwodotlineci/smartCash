package com.example.smartcashout.wallet.controller;

import java.math.BigDecimal;
import java.util.*;

import com.example.smartcashout.wallet.dto.WalletDTO;
import com.example.smartcashout.wallet.model.Wallet;
import com.example.smartcashout.wallet.repository.WalletRepo;
import com.example.smartcashout.user.model.User;
import com.example.smartcashout.user.repository.UserRepo;
import com.example.smartcashout.wallet.model.Balance;
import com.example.smartcashout.wallet.service.BalanceService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;


@Controller
@RequestMapping("/api/wallets")
public class WalletController {

    @Autowired
    private final WalletRepo walletRepo;
    private final UserRepo userRepo;
    private final BalanceService balanceService;

    public WalletController(WalletRepo walletRepo,
            UserRepo userRepo,
            BalanceService balanceService) {
        this.walletRepo = walletRepo;
        this.userRepo = userRepo;
        this.balanceService = balanceService;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN') or @walletSecurity.isWalletOwner(#id, #authenticatedUser)")
    public ResponseEntity<Wallet> getWalletById(
            @PathVariable UUID id,
            @AuthenticationPrincipal User authenticatedUser) {
        Wallet wallet = walletRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        return ResponseEntity.ok(wallet);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Wallet>> getAllWallets() {
        List<Wallet> wallets = walletRepo.findAll();
        return ResponseEntity.ok(wallets);
    }

    @PostMapping("/create")
    public ResponseEntity<Wallet> createWallet(
            @RequestBody WalletDTO dto) {
        Optional<User> userOpt = userRepo.findById(dto.getUserId());
        if (userOpt.isEmpty()){
            ResponseEntity.badRequest().body("User not found");
        }
        Wallet wallet = new Wallet();
        wallet.setOwner(userOpt.get());

        // Creating initial balance for the wallet
        Balance balance = balanceService.createBalance(wallet, "USD",  new BigDecimal("0.00"));
        wallet.addBalance(balance);
        walletRepo.save(wallet);
        return ResponseEntity.status(HttpStatus.CREATED).body(wallet);
    }

    @PostMapping("/addBalance2Wallet")
    public ResponseEntity<Wallet> updateWallet(
            @RequestBody WalletDTO dto) {
        UUID id = dto.getId();
        if (id == null) {
            ResponseEntity.badRequest().body("wallet not found");
        }
        Wallet wallet = walletRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Wallet not found"));

        Balance balance = balanceService.createBalance(wallet, "EUR",  new BigDecimal("0.00"));
        wallet.addBalance(balance);
        walletRepo.save(wallet);
        return ResponseEntity.status(HttpStatus.CREATED).body(wallet);
    }

}
