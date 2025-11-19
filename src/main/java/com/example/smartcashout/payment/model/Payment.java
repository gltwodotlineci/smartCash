// package com.example.smartcashout.payment.model;

// import com.example.smartcashout.wallet.model.Balance;

// import jakarta.persistence.*;

// import java.util.*;
// import java.time.OffsetDateTime;

// import org.hibernate.annotations.GenericGenerator;


// @Entity
// public class Payment {
//         @Id
//         @GeneratedValue(generator = "UUID")
//         @GenericGenerator(
//                 name = "UUID",
//                 strategy = "org.hibernate.id.UUIDGenerator"
//         )
//         @Column(updatable = false, nullable = false)
//         private UUID id;
//         private UUID purchaseId;
//         private UUID balanceId;
//         private UUID cardId;
//         @Column(nullable = false)
//         private double amount;
//         private String currency;

//         public enum PaymentMethod {
//             CARD,
//             CredidCard,
//             CASH,
//             BANK_TRANSFER,
//             ONLINE,
//             COMBINED
//         }
//         @Column(nullable = false)        
//         private PaymentMethod paymentMethod;

//         public enum StatusOptions {
//             PENDING,
//             COMPLETED,
//             FAILED,
//             CANCELLED
//         }
//         @Column(nullable = false)
//         private StatusOptions status;
//         @Column(nullable = false)        
//         private OffsetDateTime createdAt = OffsetDateTime.now();

//         public Payment() {
//         }

//         public Payment(
//             UUID id, UUID purchaseId, UUID balanceId, UUID cardId,
//             double amount, String currency, PaymentMethod paymentMethod
//         ) {
//             this.id = id;
//             this.purchaseId = purchaseId;
//             this.balanceId = balanceId;
//             this.cardId = cardId;
//             this.amount = amount;
//             this.currency = currency;
//             this.paymentMethod = paymentMethod;
//             this.createdAt = OffsetDateTime.now();
//         }

//         // Getters and setters
//         // getters
//         public UUID getId() { return id; }
//         public UUID getPurchaseId() { return purchaseId; }
//         public UUID getBalanceId() { return balanceId; }
//         public UUID getCardId() { return cardId; }
//         public double getAmount() { return amount; }
//         public String getCurrency() { return currency; }
//         public PaymentMethod getPaymentMethod() { return paymentMethod; }
//         public StatusOptions getStatus() { return status; }
//         public OffsetDateTime getCreatedAt() { return createdAt; }
//         // setters
//         public void setPurchaseId(UUID purchaseId) { this.purchaseId = purchaseId; }
//         public void setBalanceId(UUID balanceId) { this.balanceId = balanceId; }
//         public void setCardId(UUID cardId) { this.cardId = cardId; }
//         public void setAmount(double amount) { this.amount = amount; }
//         public void setCurrency(String currency) { this.currency = currency; }
//         public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
// }
