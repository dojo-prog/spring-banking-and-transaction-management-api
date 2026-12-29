package com.doj0.bank_management_api.transaction.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.common.exception.custom.transaction.LedgerTransactionNotFoundException;
import com.doj0.bank_management_api.transaction.dto.request.TransactionSearchRequest;
import com.doj0.bank_management_api.transaction.entity.LedgerTransaction;
import com.doj0.bank_management_api.transaction.repository.LedgerTransactionRepository;
import com.doj0.bank_management_api.transaction.specification.AdminTransactionSpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminTransactionService {

    private final LedgerTransactionRepository transactionRepository;

    public Page<LedgerTransaction> getLedgerTransactions(
        TransactionSearchRequest req
    ) {

        Specification<LedgerTransaction> spec =
            (root, query, cb) -> cb.conjunction();

        if (req.getKeyword() != null) {
            spec = spec.and(
                AdminTransactionSpecification.hasKeyword(req.getKeyword())
            );
        }

        if (req.getType() != null) {
            spec = spec.and(
                AdminTransactionSpecification.hasType(req.getType())
            );
        }

        if (req.getStatus() != null) {
            spec = spec.and(
                AdminTransactionSpecification.hasStatus(req.getStatus())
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

        return transactionRepository.findAll(spec, pageable);
    }

    public LedgerTransaction getLedgerTransactionById(
        UUID id
    ) {
        return transactionRepository.findById(id)
            .orElseThrow(() ->
                new LedgerTransactionNotFoundException(id)
            );
    }
}
