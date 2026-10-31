
package com.pocketplan.model;

//Import tools for creating a database table

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

//This class represents the card table 
@Entity
@Table(name = "card")
public class Card {

    //Unique ID for each card

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    private int cardNumber;

    private String bankName;

    public Card() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(int cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }
}
