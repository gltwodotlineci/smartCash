package com.example.smartcashout.wallet.service;

import com.example.smartcashout.user.model.User;
import com.example.smartcashout.wallet.dto.WalletCreation;
import com.example.smartcashout.wallet.model.Balance;
import com.example.smartcashout.wallet.model.Wallet;
import com.example.smartcashout.wallet.repository.WalletRepo;
import com.example.smartcashout.user.repository.UserRepo;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class WalletService {
    private final WalletRepo walletRepo;
    private final BalanceService balanceService;

    public WalletService(WalletRepo walletRepo, BalanceService balanceService) {
        this.walletRepo = walletRepo;
        this.balanceService = balanceService;
    }

    public Wallet getWalletById(UUID walletId) {
        return walletRepo.findById(walletId).orElseThrow(() -> new RuntimeException("Wallet not found"));
    }

    public void checkWalletOwnership(UUID walletId, UUID userId) {
        Wallet wallet = getWalletById(walletId);
        if (!wallet.getOwner().getId().equals(userId)) {
            throw new RuntimeException("User does not own the wallet");
        }
    }

    public Wallet addBalanceToWallet(UUID walletId, UUID userId, String currency, BigDecimal amount) {
        if (walletId == null || userId == null) {
            throw new IllegalArgumentException("WalletId and userId must be provided");
        }

        // fetch the wallet
        Wallet wallet = getWalletById(walletId);

        // check ownership
        checkWalletOwnership(walletId, userId);

        // create new balance
        Balance balance = balanceService.createBalance(wallet, currency, amount);

        // attach balance to wallet
        wallet.addBalance(balance);

        // save the wallet (cascade may save the balance too)
        return walletRepo.save(wallet);
    }
    
}
