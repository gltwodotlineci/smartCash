package com.example.smartcashout.wallet.model;
import com.example.smartcashout.wallet.model.Balance;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;


@Entity
public class Transaction {
        @Id
        @GeneratedValue(generator = "UUID")
        @GenericGenerator(
                name = "UUID",
                strategy = "org.hibernate.id.UUIDGenerator"
        )
        @Column(updatable = false, nullable = false)
        private UUID id;

        @Column(nullable = false)        
        @ManyToOne
        @JsonIgnore
        @JoinColumn(name = "balance_id")
        private Balance balance;

        private UUID cardId;

        @Column(nullable = false)
        private BigDecimal amount;

        private String currency;
        public enum OptionTypes {
            PURCHASE,
            REFUND,
            ADMIN,
            TRANSFER_IN,
            TRANSFER_OUT,
            ADJUSTMENT,
            OTHER
        }
        private OptionTypes type;


        public enum StatusOptions {
            PENDING,
            SUCCESS,
            FAILED
        }
        @Column(nullable = false)
        public StatusOptions status;
        @Column(nullable = false)
        private OffsetDateTime createdAt = OffsetDateTime.now();

        public Transaction() {

        }
        public Transaction(
            Balance balance, UUID cardId, BigDecimal amount,
            String currency, OptionTypes type,
            StatusOptions status
        ){
            this.id = id;
            this.balance = balance;
            this.cardId = cardId;
            this.amount = amount;
            this.currency = currency;
            this.type = type;
            this.status = status;
            this.createdAt = OffsetDateTime.now();
        }

        // Getters and setters
        // getters
        public UUID getId() {return id;}
        public Balance getBalance() {return balance;}
        public UUID getCardId() {return cardId;}
        public BigDecimal getAmount() {return amount;}
        public String getCurrency() {return currency;}
        public OptionTypes getType() {return type;}
        public StatusOptions getStatus() {return status;}
        public OffsetDateTime getCreatedAt() {return createdAt;}
        // setters
        public void setBalance(Balance balance) {this.balance = balance;}
        public void setCardId(UUID cardId) {this.cardId = cardId;}
        public void setAmount(BigDecimal amount) {this.amount = amount;}
        public void setCurrency(String currency) {this.currency = currency;}
        public void setType(OptionTypes type) {this.type = type;}
        public void setStatus(StatusOptions status) {this.status = status;}
}
