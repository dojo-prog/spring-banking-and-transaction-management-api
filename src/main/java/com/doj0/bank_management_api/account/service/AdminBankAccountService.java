package com.doj0.bank_management_api.account.service;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.account.dto.request.BankAccountSearchRequest;
import com.doj0.bank_management_api.account.dto.request.UpdateAccountStatusRequest;
import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.enums.BankAccountStatus;
import com.doj0.bank_management_api.account.repository.BankAccountRepository;
import com.doj0.bank_management_api.account.specification.BankAccountSpecification;
import com.doj0.bank_management_api.account.validation.BankAccountValidation;
import com.doj0.bank_management_api.common.exception.custom.account.AccountClosureNotAllowedException;
import com.doj0.bank_management_api.common.exception.custom.account.BankAccountNotFoundException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminBankAccountService {

    private final BankAccountRepository accountRepository;

    public Page<BankAccount> getAccounts(
        BankAccountSearchRequest req
    ) {
        Specification<BankAccount> spec =
            (root, query, cb) -> cb.conjunction();

        if (req.getKeyword() != null) {
            spec = spec.and(
                BankAccountSpecification.hasKeyword(req.getKeyword())
            );
        }

        if (req.getCustomerId() != null) {
            spec = spec.and(
                BankAccountSpecification.belongsToCustomer(
                    req.getCustomerId()
                )
            );
        }

        if (req.getStatus() != null) {
            spec = spec.and(
                BankAccountSpecification.hasStatus(req.getStatus())
            );
        }

        if (req.getMinBalance() != null) {
            spec = spec.and(
                BankAccountSpecification.hasMinBalance(req.getMinBalance())
            );
        }

        if (req.getMaxBalance() != null) {
            spec = spec.and(
                BankAccountSpecification.hasMaxBalance(req.getMaxBalance())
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

        return accountRepository.findAll(spec, pageable);
    }

    public BankAccount getAccountById(
        UUID id
    ) {
        return accountRepository.findById(id)
            .orElseThrow(() ->
                new BankAccountNotFoundException(id)
            );
    }

    @Transactional
    public BankAccount updateAccountStatus(
        UUID id,
        UpdateAccountStatusRequest req
    ) {
        BankAccount account = accountRepository.findByIdForUpdate(id)
            .orElseThrow(() ->
                new BankAccountNotFoundException(id)
            );

        BankAccountValidation.validateStatusTransition(
            account.getStatus(),
            req.getNewStatus()
        );

        if (req.getNewStatus() == BankAccountStatus.CLOSED
            && account.getBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw new AccountClosureNotAllowedException(
                id,
                account.getBalance()
            );
        }

        account.setStatus(req.getNewStatus());

        return account;
    }
}
