package com.pocketplan.repository;



import com.pocketplan.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.UUID;

public interface StudentRepository extends JpaRepository<Student, UUID> {

    List<Student> findByLastNameIgnoreCaseOrderByFirstNameAsc(String lastName);

    @Query("SELECT DISTINCT e.student FROM Expense e WHERE e.wallet.id = :walletId")
    List<Student> findByWalletId(@Param("walletId") UUID walletId);
}
