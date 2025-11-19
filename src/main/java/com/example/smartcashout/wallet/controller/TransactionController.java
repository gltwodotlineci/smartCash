package com.example.smartcashout.wallet.controller;
import com.example.smartcashout.wallet.model.Transaction;
import com.example.smartcashout.wallet.model.Balance;
import com.example.smartcashout.wallet.model.Card;
import com.example.smartcashout.wallet.service.TransactionService;
import com.example.smartcashout.wallet.repository.TransactionRepo;
import com.example.smartcashout.wallet.repository.BalanceRepo;
import com.example.smartcashout.wallet.repository.CardRepo;

import java.util.*;


@Controller
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionRepo transactionRepo;
    private final BalanceRepo balanceRepo;
    private final CardRepo cardRepo;

    public TransactionController(TransactionRepo transactionRepo, BalanceRepo balanceRepo, CardRepo cardRepo) {
        this.transactionRepo = transactionRepo;
        this.balanceRepo = balanceRepo;
        this.cardRepo = cardRepo;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable UUID id) {

    }

    @GetMapping("/all")
    public ResponseEntity<List<Transaction>> getAllTransactions() {

    }

    @PostMapping("/create")
    public ResponseEntity<Transaction> createTransaction(@RequestBody Transaction transaction) {

    }
    
}
