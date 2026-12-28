package com.doj0.bank_management_api.transaction.mappers;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.account.mappers.BankAccountMapper;
import com.doj0.bank_management_api.transaction.dto.response.LedgerEntryResponse;
import com.doj0.bank_management_api.transaction.entity.LedgerEntry;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LedgerEntryMapper {

    private final LedgerTransactionMapper ledgerTransactionMapper;
    private final BankAccountMapper bankAccountMapper;

    public LedgerEntryResponse toResponse(LedgerEntry entity) {
        if (entity == null) {
            return null;
        }

        return new LedgerEntryResponse(
            entity.getId(),
            ledgerTransactionMapper.toReference(entity.getTransaction()),
            bankAccountMapper.toReference(entity.getAccount()),
            entity.getType(),
            entity.getAmount(),
            entity.getCreatedAt()
        );
    }
}
