package com.doj0.bank_management_api.transaction.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.common.exception.custom.transaction.LedgerEntryNotFoundException;
import com.doj0.bank_management_api.transaction.dto.request.EntrySearchRequest;
import com.doj0.bank_management_api.transaction.entity.LedgerEntry;
import com.doj0.bank_management_api.transaction.repository.LedgerEntryRepository;
import com.doj0.bank_management_api.transaction.specification.EntrySpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminEntryService {

    private final LedgerEntryRepository entryRepository;

    public Page<LedgerEntry> getEntries(
        EntrySearchRequest req
    ) {
        Specification<LedgerEntry> spec =
            (root, query, cb) -> cb.conjunction();

        if (req.getKeyword() != null) {
            spec = spec.and(
                EntrySpecification.hasKeyword(req.getKeyword())
            );
        }

        if (req.getTransactionId() != null) {
            spec = spec.and(
                EntrySpecification.belongsToTransaction(
                    req.getTransactionId()
                )
            );
        }

        if (req.getAccountId() != null) {
            spec = spec.and(
                EntrySpecification.belongsToAccount(req.getAccountId())
            );
        }

        if (req.getType() != null) {
            spec = spec.and(
                EntrySpecification.hasType(req.getType())
            );
        }

        if (req.getMinAmount() != null) {
            spec = spec.and(
                EntrySpecification.hasMinAmount(req.getMinAmount())
            );
        }

        if (req.getMaxAmount() != null) {
            spec = spec.and(
                EntrySpecification.hasMaxAmount(req.getMaxAmount())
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

        return entryRepository.findAll(spec, pageable);
    }

    public LedgerEntry getEntryById(
        UUID id
    ) {
        return entryRepository.findById(id)
            .orElseThrow(() ->
                new LedgerEntryNotFoundException(id)
            );
    }
}
