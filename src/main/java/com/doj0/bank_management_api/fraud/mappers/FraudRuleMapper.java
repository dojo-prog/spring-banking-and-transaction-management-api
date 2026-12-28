package com.doj0.bank_management_api.fraud.mappers;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.fraud.dto.reference.FraudRuleReference;
import com.doj0.bank_management_api.fraud.dto.response.FraudRuleResponse;
import com.doj0.bank_management_api.fraud.entity.FraudRule;

@Component
public class FraudRuleMapper {

    public FraudRuleResponse toResponse(FraudRule entity) {
        if (entity == null) {
            return null;
        }

        return new FraudRuleResponse(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getType(),
            entity.getThreshold(),
            entity.isEnabled(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }

    public FraudRuleReference toReference(FraudRule entity) {
        if (entity == null) {
            return null;
        }

        return new FraudRuleReference(
            entity.getId(),
            entity.getName(),
            entity.getType(),
            entity.isEnabled()
        );
    }
}
