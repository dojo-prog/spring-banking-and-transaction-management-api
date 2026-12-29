package com.doj0.bank_management_api.transaction.repository;

import java.time.Instant;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doj0.bank_management_api.transaction.entity.LedgerTransaction;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionType;
import com.doj0.bank_management_api.transaction.specification.TransactionSpecification;

public interface LedgerTransactionRepository 
    extends JpaRepository<LedgerTransaction, UUID>,
    JpaSpecificationExecutor<LedgerTransaction> {

    default Page<LedgerTransaction> findCustomerTransactions(
        UUID customerId,
        Specification<LedgerTransaction> specification,
        Pageable pageable
    ) {
        Specification<LedgerTransaction> spec =
            TransactionSpecification.belongsToCustomer(customerId);

        if (specification != null) {
            spec = spec.and(specification);
        }

        return findAll(spec, pageable);
    }

    @Query("""
        SELECT COUNT(DISTINCT t)
        FROM LedgerTransaction t
        JOIN t.entries e
        WHERE e.account.id = :accountId
          AND t.createdAt >= :since
    """)
    long countRecentTransactionsForAccount(
        @Param("accountId") UUID accountId,
        @Param("since") Instant since
    );

    @Query("""
        SELECT COUNT(DISTINCT t)
        FROM LedgerTransaction t
        JOIN t.entries e
        WHERE e.account.id = :accountId
          AND t.type = :type
          AND t.createdAt >= :since
    """)
    long countRecentTransactionsForAccountByType(
        @Param("accountId") UUID accountId,
        @Param("type") LedgerTransactionType type,
        @Param("since") Instant since
    );
}
