package com.example.smartcashout.payment.model;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.*;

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
        private UUID paymentId;
        private UUID purchaseId;
        private UUID balanceId;
        private UUID cardId;
        @Column(nullable = false)
        private double amount;
        private String currency;

        public enum OptionTypes {
            PURCHASE,
            REFUND,
            ADMIN,
            TRANSFER_IN,
            TRANSFER_OUT,
            PROMOTION,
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
            UUID id, UUID paymentId, UUID purchaseId, UUID balanceId,
            UUID cardId, double amount, String currency, OptionTypes type,
            StatusOptions status
        ){
            this.id = id;
            this.paymentId = paymentId;
            this.purchaseId = purchaseId;
            this.balanceId = balanceId;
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
        public UUID getPaymentId() {return paymentId;}
        public UUID getPurchaseId() {return purchaseId;}
        public UUID getBalanceId() {return balanceId;}
        public UUID getCardId() {return cardId;}
        public double getAmount() {return amount;}
        public String getCurrency() {return currency;}
        public OptionTypes getType() {return type;}
        public StatusOptions getStatus() {return status;}
        public OffsetDateTime getCreatedAt() {return createdAt;}
        // setters
        public void setPaymentId(UUID paymentId) {this.paymentId = paymentId;}
        public void setPurchaseId(UUID purchaseId) {this.purchaseId = purchaseId;}
        public void setBalanceId(UUID balanceId) {this.balanceId = balanceId;}
        public void setCardId(UUID cardId) {this.cardId = cardId;}
        public void setAmount(double amount) {this.amount = amount;}
        public void setCurrency(String currency) {this.currency = currency;}
        public void setType(OptionTypes type) {this.type = type;}
        public void setStatus(StatusOptions status) {this.status = status;}
}
