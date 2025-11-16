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

    public boolean isWalletOwner(User authenticatedUser) {
        return !walletRepo.findAllByOwnerId(authenticatedUser.getId()).isEmpty();
    }
}
