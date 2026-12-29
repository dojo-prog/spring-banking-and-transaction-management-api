package com.doj0.bank_management_api.fraud.repository;

import java.util.Collection;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.fraud.entity.FraudAlert;
import com.doj0.bank_management_api.fraud.enums.FraudAlertStatus;

public interface FraudAlertRepository 
    extends JpaRepository<FraudAlert, UUID> {

    boolean existsByAccountIdAndTransactionIdAndFraudRuleId(
        UUID accountId,
        UUID transactionId,
        UUID fraudRuleId
    );

    long countByAccountIdAndStatusIn(
        UUID accountId,
        Collection<FraudAlertStatus> statuses
    );
}
