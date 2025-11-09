package com.example.smartcashout.wallet.service;

import com.example.smartcashout.wallet.model.Wallet;
import com.example.smartcashout.wallet.repository.WalletRepo;

import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class WalletService {
    private final WalletRepo WalletRepo;

    public WalletService(WalletRepo WalletRepo) {
        this.WalletRepo = WalletRepo;
    }

    public Wallet getWalletById(UUID walletId) {
        return WalletRepo.findById(walletId).orElseThrow(() -> new RuntimeException("Wallet not found"));
    }

    public void checkWalletOwnership(UUID walletId, UUID userId) {
        Wallet wallet = getWalletById(walletId);
        if (!wallet.getOwner().getId().equals(userId)) {
            throw new RuntimeException("User does not own the wallet");
        }
    }
    
}
