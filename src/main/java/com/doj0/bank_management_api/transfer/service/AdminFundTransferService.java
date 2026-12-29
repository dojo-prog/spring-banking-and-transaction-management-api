package com.doj0.bank_management_api.transfer.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.common.exception.custom.transfer.FundTransferNotFoundException;
import com.doj0.bank_management_api.transfer.dto.request.FundTransferSearchRequest;
import com.doj0.bank_management_api.transfer.entity.FundTransfer;
import com.doj0.bank_management_api.transfer.repository.FundTransferRepository;
import com.doj0.bank_management_api.transfer.specification.FundTransferSpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminFundTransferService {

    private final FundTransferRepository fundTransferRepository;

    public Page<FundTransfer> getTransfers(
        FundTransferSearchRequest req
    ) {
        Specification<FundTransfer> spec =
            (root, query, cb) -> cb.conjunction();

        if (req.getKeyword() != null) {
            spec = spec.and(
                FundTransferSpecification.hasKeyword(req.getKeyword())
            );
        }

        if (req.getLedgerTransactionId() != null) {
            spec = spec.and(
                FundTransferSpecification.belongsToLedgerTransaction(
                    req.getLedgerTransactionId()
                )
            );
        }

        if (req.getSenderAccountId() != null) {
            spec = spec.and(
                FundTransferSpecification.belongsToSenderAccount(
                    req.getSenderAccountId()
                )
            );
        }

        if (req.getRecipientAccountId() != null) {
            spec = spec.and(
                FundTransferSpecification.belongsToRecipientAccount(
                    req.getRecipientAccountId()
                )
            );
        }

        if (req.getStatus() != null) {
            spec = spec.and(
                FundTransferSpecification.hasStatus(req.getStatus())
            );
        }

        if (req.getMinAmount() != null) {
            spec = spec.and(
                FundTransferSpecification.hasMinAmount(req.getMinAmount())
            );
        }

        if (req.getMaxAmount() != null) {
            spec = spec.and(
                FundTransferSpecification.hasMaxAmount(req.getMaxAmount())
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

        return fundTransferRepository.findAll(spec, pageable);
    }

    public FundTransfer getTransferById(
        UUID id
    ) {
        return fundTransferRepository.findById(id)
            .orElseThrow(() ->
                new FundTransferNotFoundException(id)
            );
    }
}
