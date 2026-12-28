package com.doj0.bank_management_api.transfer.dto.response;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.doj0.bank_management_api.account.dto.reference.BankAccountReference;
import com.doj0.bank_management_api.transaction.dto.reference.LedgerTransactionReference;
import com.doj0.bank_management_api.transfer.enums.FundTransferStatus;

public record FundTransferResponse(
    UUID id,
    UUID referenceNumber,
    BankAccountReference senderAccount,
    BankAccountReference recipientAccount,
    LedgerTransactionReference ledgerTransaction,
    BigDecimal amount,
    FundTransferStatus status,
    String description,
    String failureReason,
    Instant createdAt,
    Instant completedAt
) {}
