package com.pocketplan.controller;

import com.pocketplan.model.Expense;
import com.pocketplan.model.ExpenseStatus;
import com.pocketplan.service.ExpenseService;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
   
        this.expenseService = expenseService;
    }

    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public ResponseEntity<String> save(@RequestBody Expense expense) {
        String message = expenseService.save(expense);

        if (message.equals("Expense date cannot be in the past")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        
        } else if (message.equals("Wallet already has an expense planned on that date")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.CREATED).body(message);
        }
    }

    @RequestMapping(value = "/all", method = RequestMethod.GET)
    public ResponseEntity<List<Expense>> findAll() {
        List<Expense> expenses = expenseService.findAll();
        return ResponseEntity.ok(expenses);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<?> findById(@PathVariable UUID id) {
      
        Optional<Expense> expense = expenseService.findById(id);

      
        if (expense.isPresent()) {
            return ResponseEntity.ok(expense.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("The expense with that id does not exist");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Expense expense) {
        String message = expenseService.update(id, expense);

        if (message.contains("does not exist")) {
      
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        } else {
            return ResponseEntity.ok(message);
        }
    }

    @RequestMapping(value = "/delete/{id}", method = RequestMethod.DELETE)
   
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = expenseService.delete(id);

        if (message.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        } else if (message.contains("spending reviews")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        } else {
            return ResponseEntity.ok(message);
        }
    }

    @RequestMapping(value = "/by-status", method = RequestMethod.GET)
    public ResponseEntity<List<Expense>> byStatus(@RequestParam ExpenseStatus status) {
        List<Expense> expenses = expenseService.findByStatus(status);
       
        return ResponseEntity.ok(expenses);
    }

    @RequestMapping(value = "/between", method = RequestMethod.GET)
    public ResponseEntity<List<Expense>> between(
            @RequestParam String start,
            @RequestParam String end) {

        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);

        List<Expense> expenses = expenseService.findBetween(startDate, endDate);
        return ResponseEntity.ok(expenses);
    }

    @RequestMapping(value = "/{id}/status", method = RequestMethod.PATCH)
    public ResponseEntity<String> updateStatus(
            @PathVariable UUID id,
            @RequestParam ExpenseStatus status) {

        String message = expenseService.updateStatus(id, status);

        if (message.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        } else if (message.startsWith("Cannot change")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        } else {
            return ResponseEntity.ok(message);
        }
    }

    @RequestMapping(value = "/stats/by-status", method = RequestMethod.GET)
    public ResponseEntity<List<Object[]>> statsByStatus() {
        List<Object[]> stats = expenseService.countByStatus();
        return ResponseEntity.ok(stats);
    }

    @RequestMapping(value = "/cancel-day", method = RequestMethod.PATCH)
    public ResponseEntity<String> cancelDay(
           
        @RequestParam UUID walletId,
            @RequestParam String date) {

        LocalDate parsedDate = LocalDate.parse(date);
        String message = expenseService.cancelDay(walletId, parsedDate);

        if (message.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        } else {
            return ResponseEntity.ok(message);
        }
    }

    // pagination endpoint
    @GetMapping("/page")
   
    public ResponseEntity<Page<Expense>> findPage(Pageable pageable) {
        return ResponseEntity.ok(expenseService.findPage(pageable));
    }
}