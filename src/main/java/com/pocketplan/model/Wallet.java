package com.pocketplan.model;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;
import java.util.List;
import java.util.UUID;

// This class creats the wallet table in the database
@Entity
@Table(name = "wallet")
public class Wallet {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    private String walletName;
    private String provider;
    private double monthlyLimit;

    @ManyToOne
    @JoinColumn(name = "card_id", nullable = true)
    private Card card;

    @ManyToMany
    @JoinTable(
        name = "wallet_category",
        joinColumns = @JoinColumn(name = "wallet_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private List<Category> categories;

    // This constructor creates an empty wallet
    public Wallet() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getWalletName() {
        return walletName;
    }

    public void setWalletName(String walletName) {
        this.walletName = walletName;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public double getMonthlyLimit() {
        return monthlyLimit;
    }

    public void setMonthlyLimit(double monthlyLimit) {
        this.monthlyLimit = monthlyLimit;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public List<Category> getCategories() {
        return categories;
    }

    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }
}