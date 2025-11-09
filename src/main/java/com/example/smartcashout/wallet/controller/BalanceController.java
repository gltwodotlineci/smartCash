package com.example.smartcashout.wallet.controller;

import java.util.*;
import com.example.smartcashout.wallet.model.Balance;
import com.example.smartcashout.wallet.repository.BalanceRepo;
import com.example.smartcashout.wallet.service.BalanceService;
import com.example.smartcashout.wallet.dto.BalanceDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/api/balances")
public class BalanceController {

    private final BalanceService balanceService;

    @Autowired
    private final BalanceRepo balanceRepo;

    public BalanceController(BalanceRepo balanceRepo, BalanceService balanceService) {
        this.balanceRepo = balanceRepo;
        this.balanceService = balanceService;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN') or @balanceSecurity.isBalanceOwner(#id, #authenticatedUser)")
    public ResponseEntity<Balance> getBalanceById(
            @PathVariable UUID id) {
        Optional<Balance> balanceOpt = balanceRepo.findById(id);
        if (balanceOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(balanceOpt.get());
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
    

    // @PostMapping("/create")
    // public ResponseEntity<Balance> createBalance(
    //         @RequestBody BalanceDTO balance,
    //         HttpSession session) {
    //     Optional<Wallet> walletOpt = Optional.of(new Wallet());
    //     if (walletOpt.isEmpty()){
    //         ResponseEntity.badRequest().body("Wallet not found");
    //     }
    //     Balance newBalance = new Balance();
    //     newBalance.setCurrency(balance.getCurrency());
    //     newBalance.setAmount(balance.getAmount());
    //     newBalance.setWallet(walletOpt.get());
    //     balanceRepo.save(newBalance);
    //     return ResponseEntity.status(HttpStatus.CREATED).body(newBalance);
    // }
}
