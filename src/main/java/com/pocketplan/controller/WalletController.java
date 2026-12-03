package com.pocketplan.controller;

import com.pocketplan.domain.Wallet;
import com.pocketplan.service.WalletService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Wallet wallet) {
        String message = walletService.save(wallet);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Wallet>> findAll() {
        List<Wallet> wallets = walletService.findAll();
        return ResponseEntity.ok(wallets);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable UUID id) {
        Optional<Wallet> wallet = walletService.findById(id);
        if (wallet.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The wallet with that id does not exist");
        }
        return ResponseEntity.ok(wallet.get());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Wallet wallet) {
        String message = walletService.update(id, wallet);
        if (message.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = walletService.delete(id);
        if (message.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @GetMapping("/by-category")
    public ResponseEntity<List<Wallet>> byCategory(@RequestParam String name) {
        List<Wallet> wallets = walletService.findByCategoryName(name);
        return ResponseEntity.ok(wallets);
    }

    @PutMapping("/{walletId}/categories/{categoryId}")
    public ResponseEntity<String> addCategory(@PathVariable UUID walletId, @PathVariable UUID categoryId) {
        String message = walletService.addCategory(walletId, categoryId);
        if (message.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        if (message.contains("already has")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @PatchMapping("/{walletId}/card")
    public ResponseEntity<String> moveCard(@PathVariable UUID walletId, @RequestParam int cardNumber) {
        String message = walletService.moveCard(walletId, cardNumber);
        if (message.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        if (message.contains("linked to another")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        }
        return ResponseEntity.ok(message);
    }
}