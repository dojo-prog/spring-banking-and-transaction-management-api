package com.doj0.bank_management_api.account.dto.response;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.doj0.bank_management_api.account.enums.BankAccountStatus;
import com.doj0.bank_management_api.customer.dto.reference.CustomerReference;

public record BankAccountResponse(
    UUID id,
    String accountNumber,
    CustomerReference customer,
    BigDecimal balance,
    BankAccountStatus status,
    Instant createdAt,
    Instant updatedAt
) {}
