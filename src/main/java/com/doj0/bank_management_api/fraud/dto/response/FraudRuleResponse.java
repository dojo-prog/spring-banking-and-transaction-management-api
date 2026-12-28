package com.doj0.bank_management_api.fraud.dto.response;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.doj0.bank_management_api.fraud.enums.FraudRuleType;

public record FraudRuleResponse(
    UUID id,
    String name,
    String description,
    FraudRuleType type,
    BigDecimal threshold,
    boolean enabled,
    Instant createdAt,
    Instant updatedAt
) {}
