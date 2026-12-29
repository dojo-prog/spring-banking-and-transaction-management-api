package com.doj0.bank_management_api.account.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doj0.bank_management_api.account.entity.BankAccount;

import jakarta.persistence.LockModeType;

public interface BankAccountRepository 
    extends JpaRepository<BankAccount, UUID>,
    JpaSpecificationExecutor<BankAccount> {

    Optional<BankAccount> findByAccountNumber(String accountNumber);

    Optional<BankAccount> findByIdAndCustomerId(UUID accountId, UUID customerId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT a
        FROM BankAccount a
        WHERE a.id = :id
    """)
    Optional<BankAccount> findByIdForUpdate(
        @Param("id") UUID id
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT a
        FROM BankAccount a
        WHERE a.id = :accountId
            AND a.customer.id = :customerId
    """)
    Optional<BankAccount> findByIdAndCustomerIdForUpdate(
        @Param("accountId") UUID accountId,
        @Param("customerId") UUID customerId
    );

    boolean existsByAccountNumber(String accountNumber);

    long countByCustomerId(UUID customerId);
}
