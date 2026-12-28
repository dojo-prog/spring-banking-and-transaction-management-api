package com.doj0.bank_management_api.limit.dto.response;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.doj0.bank_management_api.account.dto.reference.BankAccountReference;
import com.doj0.bank_management_api.limit.enums.TransactionLimitPeriod;
import com.doj0.bank_management_api.limit.enums.TransactionLimitType;

public record TransactionLimitResponse(
    UUID id,
    BankAccountReference account,
    TransactionLimitType type,
    BigDecimal limitAmount,
    TransactionLimitPeriod period,
    boolean enabled,
    Instant createdAt,
    Instant updatedAt
) {}
