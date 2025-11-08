package com.example.smartcashout.wallet.controller;

import java.util.*;

import com.example.smartcashout.wallet.dto.WalletDTO;
import com.example.smartcashout.wallet.model.Wallet;
import com.example.smartcashout.wallet.repository.WalletRepo;
import com.example.smartcashout.user.model.User;
import com.example.smartcashout.user.repository.UserRepo;
import jakarta.servlet.http.HttpSession;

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

    public WalletController(WalletRepo walletRepo, UserRepo userRepo) {
        this.walletRepo = walletRepo;
        this.userRepo = userRepo;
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

        walletRepo.save(wallet);
        return ResponseEntity.status(HttpStatus.CREATED).body(wallet);
    }

    @PostMapping("/update")
    public ResponseEntity<Wallet> updateWallet(
            @RequestBody WalletDTO dto) {
        UUID id = dto.getId();
        if (id == null) {
            ResponseEntity.badRequest().body("wallet not found");
        }
        Wallet wallet = walletRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Wallet not found"));
        return ResponseEntity.status(HttpStatus.CREATED).body(wallet);

    }

}
