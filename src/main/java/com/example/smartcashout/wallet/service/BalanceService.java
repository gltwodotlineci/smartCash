package com.example.smartcashout.wallet.service;
import com.example.smartcashout.wallet.model.Balance;
import com.example.smartcashout.wallet.repository.BalanceRepo;
import com.example.smartcashout.wallet.model.Wallet;
import com.example.smartcashout.user.model.User;
import com.example.smartcashout.user.model.User.UserRole;

import java.math.BigDecimal;
import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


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
        BigDecimal actualAmount = balance.getAmount();
        BigDecimal newAmount = actualAmount.add(amount);
        balance.setAmount(newAmount);
        return balanceRepo.save(balance);
    }

    public Balance userBalance(UUID id, User user){
        if (user.getRole().equals(UserRole.SUPER_ADMIN) || user.getRole().equals(UserRole.ADMIN)) {
            return getBalanceById(id);
        } else {
            List<Wallet> wallets = user.getWallets();
            Optional<Balance> balanceOpt = wallets.stream()
                .flatMap(wallet -> wallet.getBalances().stream()
                .filter(balance -> balance.getId().equals(id)))
                .findFirst();
            if (balanceOpt.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Balance not found");
            }
            return getBalanceById(id);
        }
    }
}
