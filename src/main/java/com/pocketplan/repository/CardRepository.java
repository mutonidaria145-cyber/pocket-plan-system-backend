package com.pocketplan.repository;
import com.pocketplan.model.Card;




import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

import java.util.UUID;

public interface CardRepository extends JpaRepository<Card, UUID> {

   
     @Query("SELECT c FROM Card c WHERE NOT EXISTS (SELECT w FROM Wallet w WHERE w.card = c) ORDER BY c.cardNumber")
    List<Card> findFreeCards();

    Optional<Card> findByCardNumber(int cardNumber);
}