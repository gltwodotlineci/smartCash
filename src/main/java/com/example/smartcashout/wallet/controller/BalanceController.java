package com.example.smartcashout.wallet.controller;

import java.util.*;
import com.example.smartcashout.wallet.model.Balance;
import com.example.smartcashout.wallet.model.Wallet;
import com.example.smartcashout.wallet.repository.BalanceRepo;
import com.example.smartcashout.wallet.service.BalanceService;
import com.example.smartcashout.user.model.User;
import com.example.smartcashout.user.model.User.UserRole;
import com.example.smartcashout.user.repository.UserRepo;
import com.example.smartcashout.wallet.dto.BalanceDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


@Controller
@RequestMapping("/api/balances")
public class BalanceController {

    private final BalanceService balanceService;
    private final UserRepo userRepo;

    @Autowired
    private final BalanceRepo balanceRepo;

    public BalanceController(BalanceRepo balanceRepo, BalanceService balanceService, UserRepo userRepo) {
        this.balanceRepo = balanceRepo;
        this.balanceService = balanceService;
        this.userRepo = userRepo;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN') or isAuthenticated()")
    public ResponseEntity<Balance> getBalanceById(
            @PathVariable UUID id,
            @AuthenticationPrincipal User authenticatedUser) {

        User user = userRepo.findById(authenticatedUser.getId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        // Geting the balance for the admin or the user
        Balance balance = balanceService.userBalance(id, user);
        return ResponseEntity.ok(balance);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Balance>> getAllBalances() {
        List<Balance> balances = balanceRepo.findAll();
        return ResponseEntity.ok(balances);
    }

    @PostMapping("/updateAmount")
    public ResponseEntity<Balance> updateBalanceAmount(
            @RequestBody BalanceDTO balanceDTO) {
        Balance balance = balanceService.updateBalance(balanceDTO.getId(), balanceDTO.getAmount());
        return ResponseEntity.status(HttpStatus.UPGRADE_REQUIRED).body(balance);
    }

}
