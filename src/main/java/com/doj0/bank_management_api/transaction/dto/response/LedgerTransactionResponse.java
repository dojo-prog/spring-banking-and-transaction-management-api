package com.doj0.bank_management_api.transaction.dto.response;

import java.time.Instant;
import java.util.UUID;

import com.doj0.bank_management_api.transaction.enums.LedgerTransactionStatus;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionType;

public record LedgerTransactionResponse(
    UUID id,
    UUID referenceNumber,
    LedgerTransactionType type,
    LedgerTransactionStatus status,
    String description,
    Instant createdAt,
    Instant postedAt
) {}
