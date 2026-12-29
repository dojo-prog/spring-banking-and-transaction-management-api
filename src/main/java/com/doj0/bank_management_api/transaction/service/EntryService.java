package com.doj0.bank_management_api.transaction.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.security.auth.service.AuthService;
import com.doj0.bank_management_api.security.user.entity.User;
import com.doj0.bank_management_api.transaction.dto.request.EntrySearchRequest;
import com.doj0.bank_management_api.transaction.entity.LedgerEntry;
import com.doj0.bank_management_api.transaction.repository.LedgerEntryRepository;
import com.doj0.bank_management_api.transaction.specification.EntrySpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EntryService {

    private final LedgerEntryRepository entryRepository;

    private final AuthService authService;

    public Page<LedgerEntry> getCustomerEntries(
        Authentication authentication,
        EntrySearchRequest req
    ) {
        User user = authService.getCurrentUser(authentication);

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

        return entryRepository.findCustomerEntries(
            user.getCustomer().getId(),
            spec,
            pageable
        );
    }
}
