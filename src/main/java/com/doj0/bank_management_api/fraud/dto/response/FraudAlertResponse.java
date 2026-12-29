package com.doj0.bank_management_api.fraud.dto.response;

import java.time.Instant;
import java.util.UUID;

import com.doj0.bank_management_api.account.dto.reference.BankAccountReference;
import com.doj0.bank_management_api.fraud.dto.reference.FraudRuleReference;
import com.doj0.bank_management_api.fraud.enums.FraudAlertStatus;
import com.doj0.bank_management_api.fraud.enums.FraudRiskLevel;
import com.doj0.bank_management_api.security.user.dto.reference.UserReference;
import com.doj0.bank_management_api.transaction.dto.reference.LedgerTransactionReference;

public record FraudAlertResponse(
    UUID id,
    BankAccountReference account,
    LedgerTransactionReference transaction,
    FraudRuleReference fraudRule,
    FraudRiskLevel riskLevel,
    FraudAlertStatus status,
    String description,
    Instant createdAt,
    Instant reviewedAt,
    UserReference reviewer
) {}
