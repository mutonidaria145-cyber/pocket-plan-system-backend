package com.pocketplan.repository;

import com.pocketplan.domain.Card;
import com.pocketplan.domain.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.UUID;

public interface WalletRepository extends JpaRepository<Wallet, UUID> {

   
    @Query("SELECT w FROM Wallet w JOIN w.categories c WHERE LOWER(c.name) = LOWER(:name)")
    List<Wallet> findByCategoryName(@Param("name") String name);

    boolean existsByCard(Card card);
}