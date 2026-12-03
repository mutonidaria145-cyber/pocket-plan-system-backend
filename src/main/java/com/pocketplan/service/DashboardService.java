package com.pocketplan.service;



import com.pocketplan.domain.ExpenseStatus;
import com.pocketplan.repository.CardRepository;
import com.pocketplan.repository.ExpenseRepository;
import com.pocketplan.repository.SpendingReviewRepository;
import com.pocketplan.repository.StudentRepository;
import com.pocketplan.repository.WalletRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final StudentRepository studentRepository;
    private final WalletRepository walletRepository;
    private final CardRepository cardRepository;
    private final ExpenseRepository expenseRepository;
    private final SpendingReviewRepository spendingReviewRepository;

    public DashboardService(StudentRepository studentRepository,
                            WalletRepository walletRepository,
                            CardRepository cardRepository,
                            ExpenseRepository expenseRepository,
                            SpendingReviewRepository spendingReviewRepository) {
        this.studentRepository = studentRepository;
        this.walletRepository = walletRepository;
        this.cardRepository = cardRepository;
        this.expenseRepository = expenseRepository;
        this.spendingReviewRepository = spendingReviewRepository;
    }

    public Map<String, Long> summary() {
        Map<String, Long> summaryMap = new LinkedHashMap<>();

        summaryMap.put("students", studentRepository.count());
        summaryMap.put("wallets", walletRepository.count());
        summaryMap.put("freeCards", (long) cardRepository.findFreeCards().size());
        summaryMap.put("expensesToday", (long) expenseRepository
                .findByExpenseDateBetweenOrderByExpenseDateAsc(LocalDate.now(), LocalDate.now()).size());
        summaryMap.put("planned", (long) expenseRepository
                .findByStatusOrderByExpenseDateAsc(ExpenseStatus.PLANNED).size());
        summaryMap.put("spendingReviews", spendingReviewRepository.count());

        return summaryMap;
    }
}