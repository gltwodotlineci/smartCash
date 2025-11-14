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
import com.example.smartcashout.wallet.dto.BalanceDTO;
import com.example.smartcashout.wallet.dto.WalletCreation;
import com.example.smartcashout.wallet.dto.WalletRepDto;
import com.example.smartcashout.wallet.service.WalletService;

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
    private final WalletService walletService;

    public WalletController(WalletRepo walletRepo,
            UserRepo userRepo,
            BalanceService balanceService,
            WalletService walletService) {
        this.walletRepo = walletRepo;
        this.userRepo = userRepo;
        this.balanceService = balanceService;
        this.walletService = walletService;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN') or @walletSecurity.isWalletOwner(#id, #authenticatedUser)")
    public ResponseEntity<List<WalletRepDto>> getWalletById(
            @PathVariable UUID id,
            @AuthenticationPrincipal User authenticatedUser) {
        List<Wallet> wallets = walletRepo.findAllByOwnerId(id);
        if (wallets.isEmpty()) {
            throw new RuntimeException("No wallets found for this user");
        }
        List<WalletRepDto> walletsUsr = wallets.stream()
                .map(wallet -> new WalletRepDto(
                        wallet.getId(),
                        wallet.getOwner().getId(),
                        wallet.getOwner().getUsername()
                )).toList();
        return ResponseEntity.ok(walletsUsr);
    }

    @GetMapping("/all")
    public ResponseEntity<List<WalletRepDto>> getAllWallets() {
        List<WalletRepDto> wallets = walletRepo.findAll()
                .stream()
                .map(wallet -> new WalletRepDto(
                    wallet.getId(),
                    wallet.getOwner().getId(),
                    wallet.getOwner().getUsername()
                )).toList();

        return ResponseEntity.ok(wallets);
    }

    @PostMapping("/create")
    public ResponseEntity<Wallet> createWallet(
            @RequestBody WalletCreation request) {
        UUID userId = request.getWalletDTO().getUserId();
        String currency = request.getBalanceDTO().getCurrency();
        BigDecimal amount = request.getBalanceDTO().getAmount();

        Optional<User> userOpt = userRepo.findById(userId);
        if (userOpt.isEmpty()){
            ResponseEntity.badRequest().body("User not found");
        }

        Wallet wallet = new Wallet();
        wallet.setOwner(userOpt.get());
        walletRepo.save(wallet);

        // Creating initial balance for the wallet
        Balance balance = balanceService.createBalance(wallet, currency, amount);
        wallet.addBalance(balance);
        return ResponseEntity.status(HttpStatus.CREATED).body(wallet);
    }

    @PostMapping("/addBalance2Wallet")
    public ResponseEntity<Wallet> updateWallet(
            @RequestBody WalletDTO dto,
            @RequestBody BalanceDTO balDTO) {
        UUID id = dto.getId();
        if (id == null) {
            ResponseEntity.badRequest().body("wallet not found");
        }
        Wallet wallet = walletService.getWalletById(dto.getId());
        // check wallet ownership
        walletService.checkWalletOwnership(dto.getId(), dto.getUserId());
        Balance balance = balanceService.createBalance(wallet, balDTO.getCurrency(),  balDTO.getAmount());
        wallet.addBalance(balance);
        walletRepo.save(wallet);
        return ResponseEntity.status(HttpStatus.CREATED).body(wallet);
    }

}
