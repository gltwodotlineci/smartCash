package com.example.smartcashout.wallet.security;

import org.springframework.stereotype.Component;
import java.util.*;
import com.example.smartcashout.wallet.repository.BalanceRepo;
import com.example.smartcashout.user.model.User;
import com.example.smartcashout.wallet.model.Wallet;


@Component("balanceSecurity")
public class BalanceSecurity {

    private final BalanceRepo balanceRepo;

    public BalanceSecurity(BalanceRepo balanceRepo) {
        this.balanceRepo = balanceRepo;
    }

    // public boolean isBalanceOwner(UUID balanceId, User authenticatedUser){
    //     User user = authenticatedUser;
    //     List<Wallet> wallets = user.getWallets();
    //     return wallets.stream()
    //         .flatMap(wallet -> wallet.getBalances().stream())
    //         .anyMatch(balance -> balance.getId().equals(balanceId));
    // }
}
