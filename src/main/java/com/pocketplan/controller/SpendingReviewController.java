package com.pocketplan.controller;


import com.pocketplan.model.SpendingReview;
import com.pocketplan.service.SpendingReviewService;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/spending-reviews")
public class SpendingReviewController {

    private final SpendingReviewService spendingReviewService;

    public SpendingReviewController(SpendingReviewService spendingReviewService) {
        this.spendingReviewService = spendingReviewService;
    }

    @RequestMapping(value = "/save", method = RequestMethod.POST)
    
    public ResponseEntity<String> save(@RequestParam UUID expenseId, @RequestBody SpendingReview review) {
        String message = spendingReviewService.save(expenseId, review);
        if (message.equals("The expense with that id does not exist")) {
        
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        } else if (message.equals("Spending reviews are only for PAID expenses")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.CREATED).body(message);
        }
    }

    @RequestMapping(value = "/student/{phone}", method = RequestMethod.GET)
   
    public ResponseEntity<List<SpendingReview>> byPhone(@PathVariable String phone) {
        List<SpendingReview> reviews = spendingReviewService.findByStudentPhone(phone);
        return ResponseEntity.ok(reviews);
    }

    @RequestMapping(value = "/delete/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<String> delete(@PathVariable UUID id) {
      
        String message = spendingReviewService.delete(id);
        if (message.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        } else {
            return ResponseEntity.ok(message);
        }
    }
}