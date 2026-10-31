
package com.pocketplan.model;

//import tools we need

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;

import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;
import java.util.UUID;

//This class creates the category table in the database

@Entity
@Table(name = "category")
public class Category {

    @Id
    @GeneratedValue
   
    @UuidGenerator
    private UUID id;

    private String name;

    @ManyToMany(mappedBy = "categories")
   
    @JsonIgnore
    private List<Wallet> wallets;

    public Category() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Wallet> getWallets() {
        return wallets;
    }

    public void setWallets(List<Wallet> wallets) {
        this.wallets = wallets;
    }
}
