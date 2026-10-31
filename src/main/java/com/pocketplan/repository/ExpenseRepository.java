package com.pocketplan.repository;


import com.pocketplan.model.Expense;
import com.pocketplan.model.ExpenseStatus;
import com.pocketplan.model.Wallet;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface ExpenseRepository extends JpaRepository<Expense, UUID> {

    List<Expense> findByStatusOrderByExpenseDateAsc(ExpenseStatus status);

   
    List<Expense> findByExpenseDateBetweenOrderByExpenseDateAsc(LocalDate start, LocalDate end);

    boolean existsByWalletAndExpenseDateAndStatusNot(Wallet wallet, LocalDate date, ExpenseStatus status);

    @Query("SELECT e.status, COUNT(e) FROM Expense e GROUP BY e.status")
    
    List<Object[]> countGroupByStatus();

   
    @Modifying
    @Query("UPDATE Expense e SET e.status = com.pocketplan.model.ExpenseStatus.CANCELLED " +
           "WHERE e.wallet.id = :walletId AND e.expenseDate = :date " +
           "AND e.status <> com.pocketplan.model.ExpenseStatus.PAID")
    int cancelByWalletAndDate(@Param("walletId") UUID walletId, @Param("date") LocalDate date);
}