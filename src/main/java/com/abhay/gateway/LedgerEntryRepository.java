package com.abhay.gateway;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LedgerEntryRepository extends JpaRepository<LedgerEntry,Long> {
    @Query(value = """
            SELECT COALESCE(SUM(
                CASE 
                    WHEN direction = 'CREDIT' THEN amount 
                    WHEN direction = 'DEBIT'  THEN -amount 
                    ELSE 0 
                END
            ), 0)
            FROM ledger_entries
            WHERE account_id = :accountId
            """, nativeQuery = true)
    Long getAccountBalance(@Param("accountId") Long accountId);

}
