package com.staples.bms.repository;

import com.staples.bms.entity.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {

    @Query("select sum(p.cost) from Purchase p where p.purchaseDate between :from and :to")
    BigDecimal totalCost(@Param("from") LocalDate from, @Param("to") LocalDate to);
}
