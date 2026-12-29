package com.doj0.bank_management_api.transaction.mappers;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.transaction.dto.reference.LedgerTransactionReference;
import com.doj0.bank_management_api.transaction.dto.response.LedgerTransactionResponse;
import com.doj0.bank_management_api.transaction.entity.LedgerTransaction;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionStatus;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionType;

@Component
public class LedgerTransactionMapper {

    public LedgerTransaction toEntity(
        UUID referenceNumber,
        LedgerTransactionType type, 
        LedgerTransactionStatus status, 
        String description
    ) {
        LedgerTransaction lt = new LedgerTransaction();
        lt.setReferenceNumber(referenceNumber);
        lt.setType(type);
        lt.setStatus(status);
        lt.setDescription(description);

        return lt;
    }

    public LedgerTransactionResponse toResponse(LedgerTransaction entity) {
        if (entity == null) {
            return null;
        }

        return new LedgerTransactionResponse(
            entity.getId(),
            entity.getReferenceNumber(),
            entity.getType(),
            entity.getStatus(),
            entity.getDescription(),
            entity.getCreatedAt(),
            entity.getPostedAt()
        );
    }

    public LedgerTransactionReference toReference(LedgerTransaction entity) {
        if (entity == null) {
            return null;
        }

        return new LedgerTransactionReference(
            entity.getId(),
            entity.getReferenceNumber(),
            entity.getType(),
            entity.getStatus()
        );
    }
}
