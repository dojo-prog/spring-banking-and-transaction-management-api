package com.doj0.bank_management_api.account.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;

import com.doj0.bank_management_api.account.entity.BankAccount;

import jakarta.persistence.LockModeType;

public interface BankAccountRepository 
    extends JpaRepository<BankAccount, UUID>,
    JpaSpecificationExecutor<BankAccount> {

    Optional<BankAccount> findByAccountNumber(String accountNumber);

    Optional<BankAccount> findByIdAndCustomerId(UUID accountId, UUID customerId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<BankAccount> findByIdForUpdate(UUID id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<BankAccount> findByIdAndCustomerIdForUpdate(UUID accountId, UUID customerId);    

    boolean existsByAccountNumber(String accountNumber);

    long countByCustomerId(UUID customerId);
}
