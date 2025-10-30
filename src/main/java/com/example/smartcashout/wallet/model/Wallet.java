package com.example.smartcashout.wallet.model;
import com.example.smartcashout.user.model.User;
import java.math.BigDecimal;
import java.util.*;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.annotations.GenericGenerator;


@Entity
public class Wallet {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(
        name = "UUID",
        strategy = "org.hibernate.id.UUIDGenerator"
    )
    @Column(updatable = false, nullable = false)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User owner;

    @OneToMany(mappedBy = "wallet", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Balance> balances = new ArrayList<>();

    public Wallet() {
    }

    public Wallet(User owner) {
        this.owner = owner;
    }

    public UUID getId() {
        return id;
    }

    public User getOwner() {
        return owner;
    }

    public List<Balance> getBalances() {
        return balances;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

}
