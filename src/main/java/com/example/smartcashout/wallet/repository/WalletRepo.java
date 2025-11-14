package com.example.smartcashout.wallet.repository;


import com.example.smartcashout.user.model.User;
import com.example.smartcashout.wallet.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.List;
import java.util.UUID;



@Repository
public interface WalletRepo extends JpaRepository<Wallet, UUID> {
    Optional<Wallet> findById(UUID id);
    List<Wallet> findAllByOwnerId(UUID userId);
}
