package com.example.smartcashout.wallet.repository;

import com.example.smartcashout.wallet.model.Balance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.*;


@Repository
public interface BalanceRepo extends JpaRepository<Balance, UUID> {

}
