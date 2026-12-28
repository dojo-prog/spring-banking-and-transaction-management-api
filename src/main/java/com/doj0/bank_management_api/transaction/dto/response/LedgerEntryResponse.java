package com.doj0.bank_management_api.transaction.dto.response;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.doj0.bank_management_api.account.dto.reference.BankAccountReference;
import com.doj0.bank_management_api.transaction.dto.reference.LedgerTransactionReference;
import com.doj0.bank_management_api.transaction.enums.LedgerEntryType;

public record LedgerEntryResponse(
    UUID id,
    LedgerTransactionReference transaction,
    BankAccountReference account,
    LedgerEntryType type,
    BigDecimal amount,
    Instant createdAt
) {}
