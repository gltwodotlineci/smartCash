package com.example.smartcashout.wallet.service;

import com.example.smartcashout.user.model.User;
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
    private final UserRepo userRepo;

    public WalletService(WalletRepo walletRepo, UserRepo userRepo) {
        this.walletRepo = walletRepo;
        this.userRepo = userRepo;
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

    // public void createWallet(UUID userId) {

    //     Optional<User> userOpt = userRepo.findById(userId);
    //     if (userOpt.isEmpty()) {
    //         throw new RuntimeException("User not found");
    //     }

    //     Wallet wallet = new Wallet();
    //     wallet.setOwner(userOpt.get());
    //     walletRepo.save(wallet);
    // }
    
}
