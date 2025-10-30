package com.example.smartcashout.wallet.model;
import com.example.smartcashout.user.model.User;
import java.util.*;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.annotations.GenericGenerator;
import java.util.UUID;


@Entity
public class Card {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(
        name = "UUID",
        strategy = "org.hibernate.id.UUIDGenerator"
    )
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(unique = true, updatable = false, nullable = false)
    private String tagId;

    private String cardNumber;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User owner;

    public Card() {
    }

    public Card(String tagId, String cardNumber, User owner) {
        this.tagId = tagId;
        this.cardNumber = cardNumber;
        this.owner = owner;
    }
}
