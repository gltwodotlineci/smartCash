package com.example.smartcashout.wallet.security;

import org.springframework.stereotype.Component;
import java.util.UUID;
import com.example.smartcashout.wallet.repository.WalletRepo;
import com.example.smartcashout.user.model.User;


@Component("walletSecurity")
public class WalletSecurity {

    private final WalletRepo walletRepo;

    public WalletSecurity(WalletRepo walletRepo) {
        this.walletRepo = walletRepo;
    }

    public boolean isWalletOwner(UUID walletId, User authenticatedUser) {
        return walletRepo.findById(walletId)
                .map(wallet-> wallet.getOwner().getId().equals(authenticatedUser.getId()))
                .orElse(false);
    }
}
