package com.doj0.bank_management_api.limit.dto.reference;

import java.math.BigDecimal;
import java.util.UUID;

import com.doj0.bank_management_api.limit.enums.TransactionLimitPeriod;
import com.doj0.bank_management_api.limit.enums.TransactionLimitType;

public record TransactionLimitReference(
    UUID id,
    TransactionLimitType type,
    BigDecimal limitAmount,
    TransactionLimitPeriod period
) {}
