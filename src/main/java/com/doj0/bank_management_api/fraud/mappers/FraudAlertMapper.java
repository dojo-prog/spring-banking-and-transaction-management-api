package com.doj0.bank_management_api.fraud.mappers;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.account.mappers.BankAccountMapper;
import com.doj0.bank_management_api.fraud.dto.response.FraudAlertResponse;
import com.doj0.bank_management_api.fraud.entity.FraudAlert;
import com.doj0.bank_management_api.security.user.mappers.UserMapper;
import com.doj0.bank_management_api.transaction.mappers.LedgerTransactionMapper;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class FraudAlertMapper {

    private final BankAccountMapper bankAccountMapper;
    private final LedgerTransactionMapper ledgerTransactionMapper;
    private final FraudRuleMapper fraudRuleMapper;
    private final UserMapper userMapper;

    public FraudAlertResponse toResponse(FraudAlert entity) {
        if (entity == null) {
            return null;
        }

        return new FraudAlertResponse(
            entity.getId(),
            bankAccountMapper.toReference(entity.getAccount()),
            ledgerTransactionMapper.toReference(entity.getTransaction()),
            fraudRuleMapper.toReference(entity.getFraudRule()),
            entity.getRiskLevel(),
            entity.getStatus(),
            entity.getDescription(),
            entity.getCreatedAt(),
            entity.getReviewedAt(),
            userMapper.toReference(entity.getReviewer())
        );
    }
}
