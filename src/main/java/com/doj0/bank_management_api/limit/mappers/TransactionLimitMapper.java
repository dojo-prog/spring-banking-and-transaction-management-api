package com.doj0.bank_management_api.limit.mappers;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.mappers.BankAccountMapper;
import com.doj0.bank_management_api.limit.dto.reference.TransactionLimitReference;
import com.doj0.bank_management_api.limit.dto.request.UpdateTransactionLimitRequest;
import com.doj0.bank_management_api.limit.dto.response.TransactionLimitResponse;
import com.doj0.bank_management_api.limit.entity.TransactionLimit;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TransactionLimitMapper {

    private final BankAccountMapper bankAccountMapper;

    public TransactionLimit toEntity(
        UpdateTransactionLimitRequest request,
        BankAccount account
    ) {
        TransactionLimit entity = new TransactionLimit();
        updateEntity(request, entity, account);
        return entity;
    }

    public void updateEntity(
        UpdateTransactionLimitRequest request,
        TransactionLimit entity,
        BankAccount account
    ) {
        entity.setAccount(account);
        entity.setType(request.getType());
        entity.setLimitAmount(request.getLimitAmount());
        entity.setPeriod(request.getPeriod());
        entity.setEnabled(request.isEnabled());
    }

    public TransactionLimitResponse toResponse(TransactionLimit entity) {
        if (entity == null) {
            return null;
        }

        return new TransactionLimitResponse(
            entity.getId(),
            bankAccountMapper.toReference(entity.getAccount()),
            entity.getType(),
            entity.getLimitAmount(),
            entity.getPeriod(),
            entity.isEnabled(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }

    public TransactionLimitReference toReference(TransactionLimit entity) {
        if (entity == null) {
            return null;
        }

        return new TransactionLimitReference(
            entity.getId(),
            entity.getType(),
            entity.getLimitAmount(),
            entity.getPeriod()
        );
    }
}
