package com.doj0.bank_management_api.fraud.dto.reference;

import java.util.UUID;

import com.doj0.bank_management_api.fraud.enums.FraudRuleType;

public record FraudRuleReference(
    UUID id,
    String name,
    FraudRuleType type,
    boolean enabled
) {}
