package com.doj0.bank_management_api.fraud.repository;

import java.time.Instant;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.fraud.entity.FailedTransactionAttempt;

public interface FailedTransactionAttemptRepository
    extends JpaRepository<FailedTransactionAttempt, UUID> {

    long countByAccountIdAndCreatedAtGreaterThanEqual(
        UUID accountId,
        Instant since
    );
}
