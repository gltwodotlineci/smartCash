package com.example.smartcashout.wallet.model;
import java.math.BigDecimal;
import java.util.*;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.UUID;


@Entity
public class Balance {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(
        name = "UUID",
        strategy = "org.hibernate.id.UUIDGenerator"
    )
    @Column(updatable = false, nullable = false)

    @OneToMany(mappedBy = "balance", cascade = CascadeType.ALL, orphanRemoval = false)
    @JsonIgnore
    private List<Transaction> transactions = new ArrayList<>();

    private UUID id;
    private String currency;
    private BigDecimal amount;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "wallet_id")
    private Wallet wallet;

    public Balance() {

    }

    public Balance(String currency, BigDecimal amount, Wallet wallet) {
        this.currency = currency;
        this.amount = amount;
        this.wallet = wallet;
    }
    public UUID getId() {
        return id;
    }

    public String getCurrency() {
        return currency;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setWallet(Wallet wallet) {
        this.wallet = wallet;
    }

    public void addTransaction(Transaction transaction){
        transactions.add(transaction);
        transaction.setBalance(this);
    }
}
