package com.doj0.bank_management_api.fraud.service;

import java.time.Instant;
import java.util.EnumSet;
import java.util.Set;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.common.exception.custom.fraud.FraudAlertNotFoundException;
import com.doj0.bank_management_api.fraud.dto.request.FraudAlertSearchRequest;
import com.doj0.bank_management_api.fraud.dto.request.UpdateFraudAlertStatusRequest;
import com.doj0.bank_management_api.fraud.entity.FraudAlert;
import com.doj0.bank_management_api.fraud.enums.FraudAlertStatus;
import com.doj0.bank_management_api.fraud.repository.FraudAlertRepository;
import com.doj0.bank_management_api.fraud.specification.FraudAlertSpecification;
import com.doj0.bank_management_api.fraud.validation.FraudAlertValidator;
import com.doj0.bank_management_api.security.auth.service.AuthService;
import com.doj0.bank_management_api.security.user.entity.User;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminFraudAlertService {

    private static final Set<FraudAlertStatus> RESOLVED_STATUSES =
        EnumSet.of(
            FraudAlertStatus.CONFIRMED,
            FraudAlertStatus.FALSE_POSITIVE,
            FraudAlertStatus.DISMISSED
        );

    private final FraudAlertRepository fraudAlertRepository;
    private final AuthService authService;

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

    @Transactional
    public FraudAlert updateAlertStatus(
        UUID id,
        UpdateFraudAlertStatusRequest req,
        Authentication authentication
    ) {
        FraudAlert alert = fraudAlertRepository.findById(id)
            .orElseThrow(() ->
                new FraudAlertNotFoundException(id)
            );

        FraudAlertValidator.validateStatusTransition(
            id,
            alert.getStatus(),
            req.getNewStatus()
        );

        User reviewer = authService.getCurrentUser(authentication);

        alert.setStatus(req.getNewStatus());
        alert.setReviewer(reviewer);

        if (RESOLVED_STATUSES.contains(req.getNewStatus())) {
            alert.setReviewedAt(Instant.now());
        }

        return fraudAlertRepository.save(alert);
    }
}
