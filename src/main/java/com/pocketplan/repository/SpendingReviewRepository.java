package com.pocketplan.repository;

import com.pocketplan.model.Expense;
import com.pocketplan.model.SpendingReview;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.UUID;

public interface SpendingReviewRepository extends JpaRepository<SpendingReview, UUID> {

    @Query("SELECT s FROM SpendingReview s WHERE s.expense.student.phone = :phone ORDER BY s.reviewDate DESC")
    List<SpendingReview> findByStudentPhone(@Param("phone") String phone);

    boolean existsByExpense(Expense expense);
}
