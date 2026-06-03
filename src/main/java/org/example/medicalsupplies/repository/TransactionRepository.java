package org.example.medicalsupplies.repository;

import org.example.medicalsupplies.dto.DailyExportStatisticResponse;
import org.example.medicalsupplies.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {
    @Query("""
    SELECT new org.example.medicalsupplies.dto.response.DailyExportStatisticResponse(
        t.supply.id,
        t.supply.name,
        SUM(t.amount)
    )
    FROM Transaction t
    WHERE t.type = org.example.medicalsupplies.enums.TransactionType.EXPORT
      AND t.transactionTime BETWEEN :startDate AND :endDate
    GROUP BY t.supply.id, t.supply.name
""")
    List<DailyExportStatisticResponse> getDailyExportStatistics(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );
    @Query("""
    SELECT t.supply.name,
           SUM(t.amount)
    FROM Transaction t
    WHERE t.type = 'EXPORT'
    GROUP BY t.supply.name
    ORDER BY SUM(t.amount) DESC
""")
    List<Object[]> findTopExportSupply();
    List<DailyExportStatisticResponse> getDailyExportStatistics();
}