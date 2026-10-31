package com.pocketplan.service;

import com.pocketplan.model.Card;
import com.pocketplan.repository.CardRepository;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CardService {

    private final CardRepository cardRepository;

    public CardService(CardRepository cardRepository) {
  
        this.cardRepository = cardRepository;
    }

    public String save(Card card) {
        cardRepository.save(card);
        return "Card saved successfully";
   
    }

    public List<Card> findAll() {
        return cardRepository.findAll();
    }

   
    public Optional<Card> findById(UUID id) {
        return cardRepository.findById(id);
    }

    public String update(UUID id, Card updatedCard) {
        Optional<Card> existing = cardRepository.findById(id);
        if (existing.isPresent()) {
            Card card = existing.get();
            card.setCardNumber(updatedCard.getCardNumber());
       
            card.setBankName(updatedCard.getBankName());
            cardRepository.save(card);
            return "Card updated successfully";
        } else {
            return "The card with that id does not exist";
        }
    }

    public String delete(UUID id) {
        if (cardRepository.existsById(id)) {
            cardRepository.deleteById(id);
     
            return "Card deleted successfully";
        } else {
            return "The card with that id does not exist";
        }
    }

    public List<Card> findFreeCards() {
        return cardRepository.findFreeCards();
    }
}