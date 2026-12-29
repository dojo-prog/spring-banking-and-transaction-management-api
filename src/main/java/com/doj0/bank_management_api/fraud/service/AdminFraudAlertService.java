package com.doj0.bank_management_api.fraud.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.common.exception.custom.fraud.FraudAlertNotFoundException;
import com.doj0.bank_management_api.fraud.dto.request.FraudAlertSearchRequest;
import com.doj0.bank_management_api.fraud.entity.FraudAlert;
import com.doj0.bank_management_api.fraud.repository.FraudAlertRepository;
import com.doj0.bank_management_api.fraud.specification.FraudAlertSpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminFraudAlertService {

    private final FraudAlertRepository fraudAlertRepository;

    public Page<FraudAlert> getFraudAlerts(
        FraudAlertSearchRequest req
    ) {
        Specification<FraudAlert> spec =
            (root, query, cb) -> cb.conjunction();

        if (req.getKeyword() != null) {
            spec = spec.and(
                FraudAlertSpecification.hasKeyword(req.getKeyword())
            );
        }

        if (req.getAccountId() != null) {
            spec = spec.and(
                FraudAlertSpecification.belongsToAccount(
                    req.getAccountId()
                )
            );
        }

        if (req.getTransactionId() != null) {
            spec = spec.and(
                FraudAlertSpecification.belongsToTransaction(
                    req.getTransactionId()
                )
            );
        }

        if (req.getFraudRuleId() != null) {
            spec = spec.and(
                FraudAlertSpecification.belongsToRule(
                    req.getFraudRuleId()
                )
            );
        }

        if (req.getRuleType() != null) {
            spec = spec.and(
                FraudAlertSpecification.hasRuleType(req.getRuleType())
            );
        }

        if (req.getRiskLevel() != null) {
            spec = spec.and(
                FraudAlertSpecification.hasRiskLevel(req.getRiskLevel())
            );
        }

        if (req.getStatus() != null) {
            spec = spec.and(
                FraudAlertSpecification.hasStatus(req.getStatus())
            );
        }

        Pageable pageable = PageRequest.of(
            req.getPage(),
            req.getSize(),
            Sort.by(
                req.getDirection(),
                req.getSortBy().getField()
            )
        );

        return fraudAlertRepository.findAll(spec, pageable);
    }

    public FraudAlert getFraudAlertById(
        UUID id
    ) {
        return fraudAlertRepository.findById(id)
            .orElseThrow(() ->
                new FraudAlertNotFoundException(id)
            );
    }
}
