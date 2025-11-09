package com.example.smartcashout.wallet.service;
import com.example.smartcashout.wallet.model.Balance;
import com.example.smartcashout.wallet.repository.BalanceRepo;
import com.example.smartcashout.wallet.model.Wallet;

import java.math.BigDecimal;
import java.util.*;
import org.springframework.stereotype.Service;


@Service
public class BalanceService {
    private final BalanceRepo balanceRepo;

    public BalanceService(BalanceRepo balanceRepo) {
        this.balanceRepo = balanceRepo;
    }

    public Balance createBalance(Wallet wallet, String currency, BigDecimal amount) {
        Balance balance = new Balance();
        balance.setWallet(wallet);
        balance.setCurrency(currency);
        balance.setAmount(amount);
        return balanceRepo.save(balance);
    }

    public Balance getBalanceById(UUID id) {
        return balanceRepo.findById(id).orElseThrow(() -> new RuntimeException("Balance not found"));
    }

    public Balance updateBalance(UUID id, BigDecimal amount) {
        Balance balance = balanceRepo.findById(id).orElseThrow(() -> new RuntimeException("Balance not found"));
        balance.setAmount(amount);
        return balanceRepo.save(balance);
    }
}
