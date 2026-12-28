package com.doj0.bank_management_api.limit.dto.response;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.doj0.bank_management_api.limit.dto.reference.TransactionLimitReference;

public record TransactionLimitUsageResponse(
    UUID id,
    TransactionLimitReference limit,
    Instant periodStart,
    BigDecimal amountUsed,
    Instant createdAt,
    Instant updatedAt
) {}
