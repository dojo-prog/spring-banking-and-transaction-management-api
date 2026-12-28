package com.doj0.bank_management_api.transaction.dto.reference;

import java.util.UUID;

import com.doj0.bank_management_api.transaction.enums.LedgerTransactionStatus;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionType;

public record LedgerTransactionReference(
    UUID id,
    UUID referenceNumber,
    LedgerTransactionType type,
    LedgerTransactionStatus status
) {}
