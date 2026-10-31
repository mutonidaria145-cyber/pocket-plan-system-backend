package com.pocketplan.service;


import com.pocketplan.model.Card;
import com.pocketplan.model.Category;

import com.pocketplan.model.Wallet;
import com.pocketplan.repository.CardRepository;

import com.pocketplan.repository.CategoryRepository;
import com.pocketplan.repository.WalletRepository;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class WalletService {

    private final WalletRepository walletRepository;
    private final CategoryRepository categoryRepository;
    private final CardRepository cardRepository;

    public WalletService(WalletRepository walletRepository,
                         CategoryRepository categoryRepository,
                         CardRepository cardRepository) {
        this.walletRepository = walletRepository;
   
        this.categoryRepository = categoryRepository;
        this.cardRepository = cardRepository;
    }

    public String save(Wallet wallet) {
        walletRepository.save(wallet);
        return "Wallet saved successfully";
    }

    public List<Wallet> findAll() {
        return walletRepository.findAll();
    }

    public Optional<Wallet> findById(UUID id) {
        return walletRepository.findById(id);
    }

    public String update(UUID id, Wallet updatedWallet) {
        Optional<Wallet> existing = walletRepository.findById(id);
        if (existing.isPresent()) {
            Wallet wallet = existing.get();
        
            wallet.setWalletName(updatedWallet.getWalletName());
          
            wallet.setProvider(updatedWallet.getProvider());
            wallet.setMonthlyLimit(updatedWallet.getMonthlyLimit());
           
            wallet.setCard(updatedWallet.getCard());
            walletRepository.save(wallet);
            return "Wallet updated successfully";
        } else {
            return "The wallet with that id does not exist";
        }
    }

    public String delete(UUID id) {
        if (walletRepository.existsById(id)) {
            walletRepository.deleteById(id);
      
            return "Wallet deleted successfully";
      
        } else {
            return "The wallet with that id does not exist";
        }
    }

    public List<Wallet> findByCategoryName(String name) {
        return walletRepository.findByCategoryName(name);
    }


    public String addCategory(UUID walletId, UUID categoryId) {
        Optional<Wallet> walletOptional = walletRepository.findById(walletId);
      
        if (walletOptional.isEmpty()) {
            return "The wallet with that id does not exist";
        }

        Optional<Category> categoryOptional = categoryRepository.findById(categoryId);
        if (categoryOptional.isEmpty()) {
            return "That category does not exist";
        }

        Wallet wallet = walletOptional.get();
        Category category = categoryOptional.get();

       
        if (wallet.getCategories().contains(category)) {
            return "The wallet already has that category";
        }

        wallet.getCategories().add(category);
        walletRepository.save(wallet);
        return "Category added to the wallet";
    }

    
    public String moveCard(UUID walletId, int cardNumber) {
        Optional<Wallet> walletOptional = walletRepository.findById(walletId);
      
        if (walletOptional.isEmpty()) {
            return "The wallet with that id does not exist";
        }

      
        Optional<Card> cardOptional = cardRepository.findByCardNumber(cardNumber);
        if (cardOptional.isEmpty()) {
            return "The card with that cardNumber does not exist";
        }

        Wallet wallet = walletOptional.get();
       
        Card newCard = cardOptional.get();

        
        if (walletRepository.existsByCard(newCard) && !newCard.equals(wallet.getCard())) {
            return "That card is linked to another wallet";
        }

        wallet.setCard(newCard);
       
        walletRepository.save(wallet);
        return "Card changed successfully";
    }
}