package com.example.smartcashout.wallet.security;

import org.springframework.stereotype.Component;
import java.util.UUID;
import com.example.smartcashout.wallet.repository.BalanceRepo;
import com.example.smartcashout.wallet.model.Balance;
import com.example.smartcashout.user.model.User;


@Component("balanceSecurity")
public class BalanceSecurity {
    private final BalanceRepo balanceRepo;

    public BalanceSecurity(BalanceRepo balanceRepo) {
        this.balanceRepo = balanceRepo;
    }

    public boolean isBalanceOwner(UUID balanceId, User authenticatedUser){
        Balance balance = balanceRepo.findById(balanceId).orElse(null);
        if (balance == null) {
            return false;
        }
        return balance.getWallet().getOwner().getId().equals(authenticatedUser.getId());
    }
}
