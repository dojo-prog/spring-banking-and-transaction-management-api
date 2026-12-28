package com.doj0.bank_management_api.limit.mappers;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.limit.dto.response.TransactionLimitUsageResponse;
import com.doj0.bank_management_api.limit.entity.TransactionLimitUsage;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TransactionLimitUsageMapper {

    private final TransactionLimitMapper transactionLimitMapper;

    public TransactionLimitUsageResponse toResponse(
        TransactionLimitUsage entity
    ) {
        if (entity == null) {
            return null;
        }

        return new TransactionLimitUsageResponse(
            entity.getId(),
            transactionLimitMapper.toReference(entity.getLimit()),
            entity.getPeriodStart(),
            entity.getAmountUsed(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
}
