package com.doj0.bank_management_api.limit.repository;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.limit.entity.TransactionLimitUsage;

public interface TransactionLimitUsageRepository 
    extends JpaRepository<TransactionLimitUsage, UUID> {

    Optional<TransactionLimitUsage> findByLimitIdAndPeriodStart(
        UUID limitId,
        Instant periodStart
    );
}
