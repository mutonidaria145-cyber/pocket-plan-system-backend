package com.pocketplan.service;

import com.pocketplan.model.Expense;
import com.pocketplan.model.ExpenseStatus;
import com.pocketplan.repository.ExpenseRepository;
import com.pocketplan.repository.SpendingReviewRepository;
import com.pocketplan.repository.WalletRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final SpendingReviewRepository spendingReviewRepository;
    private final WalletRepository walletRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          SpendingReviewRepository spendingReviewRepository,
                          WalletRepository walletRepository) {
        this.expenseRepository = expenseRepository;
        this.spendingReviewRepository = spendingReviewRepository;
        this.walletRepository = walletRepository;
    }

    // D1 - reject past dates and duplicate wallet/date combinations
    public String save(Expense expense) {
        if (expense.getExpenseDate().isBefore(LocalDate.now())) {
            return "Expense date cannot be in the past";
        }

        boolean conflict = expenseRepository.existsByWalletAndExpenseDateAndStatusNot(
                expense.getWallet(), expense.getExpenseDate(), ExpenseStatus.CANCELLED);

        if (conflict) {
            return "Wallet already has an expense planned on that date";
        }

        expense.setStatus(ExpenseStatus.PLANNED);
        expenseRepository.save(expense);
        return "Expense saved successfully";
    }

    public List<Expense> findAll() {
        return expenseRepository.findAll();
    }

    public Optional<Expense> findById(UUID id) {
        return expenseRepository.findById(id);
    }

    // general update - status is not changed here, use updateStatus
    public String update(UUID id, Expense updatedExpense) {
        Optional<Expense> existing = expenseRepository.findById(id);
        if (existing.isPresent()) {
            Expense expense = existing.get();
            expense.setExpenseDate(updatedExpense.getExpenseDate());
            expense.setDescription(updatedExpense.getDescription());
            expense.setAmount(updatedExpense.getAmount());
            expense.setStudent(updatedExpense.getStudent());
            expense.setWallet(updatedExpense.getWallet());
            expenseRepository.save(expense);
            return "Expense updated successfully";
        } else {
            return "The expense with that id does not exist";
        }
    }

    // E3 - an expense with spending reviews cannot be deleted
    public String delete(UUID id) {
        Optional<Expense> existing = expenseRepository.findById(id);
        if (existing.isEmpty()) {
            return "The expense with that id does not exist";
        }

        if (spendingReviewRepository.existsByExpense(existing.get())) {
            return "That expense has spending reviews, delete them first";
        }

        expenseRepository.deleteById(id);
        return "Expense deleted successfully";
    }

    public List<Expense> findByStatus(ExpenseStatus status) {
        return expenseRepository.findByStatusOrderByExpenseDateAsc(status);
    }

    public List<Expense> findBetween(LocalDate start, LocalDate end) {
        return expenseRepository.findByExpenseDateBetweenOrderByExpenseDateAsc(start, end);
    }

    // D2 - status can only move in the allowed direction
    public String updateStatus(UUID id, ExpenseStatus newStatus) {
        Optional<Expense> existing = expenseRepository.findById(id);
        if (existing.isEmpty()) {
            return "The expense with that id does not exist";
        }

        Expense expense = existing.get();
        ExpenseStatus currentStatus = expense.getStatus();

        boolean allowed = false;

        if (currentStatus == ExpenseStatus.PLANNED) {
            if (newStatus == ExpenseStatus.PENDING || newStatus == ExpenseStatus.CANCELLED) {
                allowed = true;
            }
        } else if (currentStatus == ExpenseStatus.PENDING) {
            if (newStatus == ExpenseStatus.PAID || newStatus == ExpenseStatus.CANCELLED) {
                allowed = true;
            }
        }

        if (!allowed) {
            return "Cannot change status from " + currentStatus + " to " + newStatus;
        }

        expense.setStatus(newStatus);
        expenseRepository.save(expense);
        return "Expense status updated successfully";
    }

    public List<Object[]> countByStatus() {
        return expenseRepository.countGroupByStatus();
    }

    @Transactional
    public String cancelDay(UUID walletId, LocalDate date) {
        if (!walletRepository.existsById(walletId)) {
            return "The wallet with that id does not exist";
        }
        int cancelledCount = expenseRepository.cancelByWalletAndDate(walletId, date);
        return cancelledCount + " expenses cancelled";
    }

    // Bonus - expenses page by page
    public Page<Expense> findPage(Pageable pageable) {
        return expenseRepository.findAll(pageable);
    }
}