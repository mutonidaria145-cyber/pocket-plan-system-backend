package com.pocketplan.service;

import com.pocketplan.domain.Expense;
import com.pocketplan.domain.ExpenseStatus;
import com.pocketplan.domain.SpendingReview;
import com.pocketplan.repository.ExpenseRepository;
import com.pocketplan.repository.SpendingReviewRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SpendingReviewService {

    private final SpendingReviewRepository spendingReviewRepository;
    private final ExpenseRepository expenseRepository;

    public SpendingReviewService(SpendingReviewRepository spendingReviewRepository,
                                 ExpenseRepository expenseRepository) {
        this.spendingReviewRepository = spendingReviewRepository;
        this.expenseRepository = expenseRepository;
    }

    public String save(UUID expenseId, SpendingReview review) {
        Optional<Expense> expenseOptional = expenseRepository.findById(expenseId);

        if (expenseOptional.isEmpty()) {
            return "The expense with that id does not exist";
        }

        Expense expense = expenseOptional.get();

        if (expense.getStatus() != ExpenseStatus.PAID) {
            return "Spending reviews are only for PAID expenses";
        }

        review.setReviewDate(LocalDate.now());
        review.setExpense(expense);
        spendingReviewRepository.save(review);
        return "Spending review saved successfully";
    }

    public List<SpendingReview> findByStudentPhone(String phone) {
        return spendingReviewRepository.findByStudentPhone(phone);
    }

    public String delete(UUID id) {
        if (!spendingReviewRepository.existsById(id)) {
            return "The spending review with that id does not exist";
        }

        spendingReviewRepository.deleteById(id);
        return "Spending review deleted successfully";
    }
}