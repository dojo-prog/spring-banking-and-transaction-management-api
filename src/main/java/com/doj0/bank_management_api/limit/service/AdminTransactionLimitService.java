package com.doj0.bank_management_api.limit.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.common.exception.custom.limit.TransactionLimitNotFoundException;
import com.doj0.bank_management_api.limit.dto.request.TransactionLimitSearchRequest;
import com.doj0.bank_management_api.limit.entity.TransactionLimit;
import com.doj0.bank_management_api.limit.repository.TransactionLimitRepository;
import com.doj0.bank_management_api.limit.specification.TransactionLimitSpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminTransactionLimitService {

    private final TransactionLimitRepository limitRepository;

    public Page<TransactionLimit> getTransactionLimits(
        TransactionLimitSearchRequest req
    ) {
        Specification<TransactionLimit> spec =
            (root, query, cb) -> cb.conjunction();

        if (req.getKeyword() != null) {
            spec = spec.and(
                TransactionLimitSpecification.hasKeyword(req.getKeyword())
            );
        }

        if (req.getAccountId() != null) {
            spec = spec.and(
                TransactionLimitSpecification.belongsToAccount(
                    req.getAccountId()
                )
            );
        }

        if (req.getType() != null) {
            spec = spec.and(
                TransactionLimitSpecification.hasType(req.getType())
            );
        }

        if (req.getPeriod() != null) {
            spec = spec.and(
                TransactionLimitSpecification.hasPeriod(req.getPeriod())
            );
        }

        if (req.getEnabled() != null) {
            spec = spec.and(
                TransactionLimitSpecification.isEnabled(req.getEnabled())
            );
        }

        if (req.getMinAmount() != null) {
            spec = spec.and(
                TransactionLimitSpecification.hasMinAmount(
                    req.getMinAmount()
                )
            );
        }

        if (req.getMaxAmount() != null) {
            spec = spec.and(
                TransactionLimitSpecification.hasMaxAmount(
                    req.getMaxAmount()
                )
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

        return limitRepository.findAll(spec, pageable);
    }

    public TransactionLimit getTransactionLimitById(
        UUID id
    ) {
        return limitRepository.findById(id)
            .orElseThrow(() ->
                new TransactionLimitNotFoundException(id)
            );
    }
}
