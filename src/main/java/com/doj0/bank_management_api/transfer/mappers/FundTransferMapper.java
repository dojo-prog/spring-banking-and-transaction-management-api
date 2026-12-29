package com.doj0.bank_management_api.transfer.mappers;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.mappers.BankAccountMapper;
import com.doj0.bank_management_api.transaction.entity.LedgerTransaction;
import com.doj0.bank_management_api.transaction.mappers.LedgerTransactionMapper;
import com.doj0.bank_management_api.transfer.dto.request.UpdateTransferStatus;
import com.doj0.bank_management_api.transfer.dto.response.FundTransferResponse;
import com.doj0.bank_management_api.transfer.entity.FundTransfer;
import com.doj0.bank_management_api.transfer.enums.FundTransferStatus;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class FundTransferMapper {

    private final BankAccountMapper bankAccountMapper;
    private final LedgerTransactionMapper ledgerTransactionMapper;

    public FundTransfer toEntity(
        UUID referenceNumber,
        BankAccount senderAccount,
        BankAccount recipientAccount,
        LedgerTransaction ledgerTransaction,
        BigDecimal amount,
        FundTransferStatus status
    ) {
        FundTransfer fundTransfer = new FundTransfer();

        fundTransfer.setReferenceNumber(referenceNumber);
        fundTransfer.setSenderAccount(senderAccount);
        fundTransfer.setRecipientAccount(recipientAccount);
        fundTransfer.setLedgerTransaction(ledgerTransaction);
        fundTransfer.setAmount(amount);
        fundTransfer.setStatus(status);

        return fundTransfer;
    }

    public void updateStatus(
        UpdateTransferStatus request,
        FundTransfer entity
    ) {
        entity.setStatus(request.getNewStatus());
    }

    public FundTransferResponse toResponse(FundTransfer entity) {
        if (entity == null) {
            return null;
        }

        return new FundTransferResponse(
            entity.getId(),
            entity.getReferenceNumber(),
            bankAccountMapper.toReference(entity.getSenderAccount()),
            bankAccountMapper.toReference(entity.getRecipientAccount()),
            ledgerTransactionMapper.toReference(entity.getLedgerTransaction()),
            entity.getAmount(),
            entity.getStatus(),
            entity.getDescription(),
            entity.getFailureReason(),
            entity.getCreatedAt(),
            entity.getCompletedAt()
        );
    }
}
