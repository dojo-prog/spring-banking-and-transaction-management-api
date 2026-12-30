package com.doj0.bank_management_api.transaction.service;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.function.Supplier;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.enums.BankAccountStatus;
import com.doj0.bank_management_api.account.repository.BankAccountRepository;
import com.doj0.bank_management_api.common.exception.custom.InvalidAmountException;
import com.doj0.bank_management_api.common.exception.custom.account.BankAccountNotActiveException;
import com.doj0.bank_management_api.common.exception.custom.account.BankAccountNotFoundException;
import com.doj0.bank_management_api.common.exception.custom.account.InsufficientFundsException;
import com.doj0.bank_management_api.common.exception.custom.transfer.SelfTransferNotAllowedException;
import com.doj0.bank_management_api.fraud.service.FraudDetectionService;
import com.doj0.bank_management_api.idempotency.entity.IdempotencyKey;
import com.doj0.bank_management_api.idempotency.enums.IdempotencyOperation;
import com.doj0.bank_management_api.idempotency.enums.IdempotencyStatus;
import com.doj0.bank_management_api.idempotency.service.IdempotencyService;
import com.doj0.bank_management_api.limit.enums.TransactionLimitType;
import com.doj0.bank_management_api.limit.service.TransactionLimitService;
import com.doj0.bank_management_api.security.auth.service.AuthService;
import com.doj0.bank_management_api.security.user.entity.User;
import com.doj0.bank_management_api.transaction.dto.request.DepositRequest;
import com.doj0.bank_management_api.transaction.dto.request.TransactionSearchRequest;
import com.doj0.bank_management_api.transaction.dto.request.TransferRequest;
import com.doj0.bank_management_api.transaction.dto.request.WithdrawalRequest;
import com.doj0.bank_management_api.transaction.dto.response.LedgerTransactionResponse;
import com.doj0.bank_management_api.transaction.entity.LedgerEntry;
import com.doj0.bank_management_api.transaction.entity.LedgerTransaction;
import com.doj0.bank_management_api.transaction.enums.LedgerEntryType;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionStatus;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionType;
import com.doj0.bank_management_api.transaction.mappers.LedgerEntryMapper;
import com.doj0.bank_management_api.transaction.mappers.LedgerTransactionMapper;
import com.doj0.bank_management_api.transaction.repository.LedgerEntryRepository;
import com.doj0.bank_management_api.transaction.repository.LedgerTransactionRepository;
import com.doj0.bank_management_api.transaction.specification.TransactionSpecification;
import com.doj0.bank_management_api.transfer.entity.FundTransfer;
import com.doj0.bank_management_api.transfer.enums.FundTransferStatus;
import com.doj0.bank_management_api.transfer.mappers.FundTransferMapper;
import com.doj0.bank_management_api.transfer.repository.FundTransferRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private static final int CREATED_STATUS = 201;

    private final LedgerTransactionRepository transactionRepository;
    private final LedgerEntryRepository entryRepository;
    private final BankAccountRepository accountRepository;
    private final FundTransferRepository fundTransferRepository;

    private final AuthService authService;
    private final TransactionLimitService limitService;
    private final FraudDetectionService fraudDetectionService;
    private final IdempotencyService idempotencyService;

    private final LedgerTransactionMapper transactionMapper;
    private final LedgerEntryMapper entryMapper;
    private final FundTransferMapper fundTransferMapper;

    @Transactional
    public LedgerTransactionResponse deposit(
        Authentication authentication,
        String idempotencyKey,
        DepositRequest req
    ) {
        User user = authService.getCurrentUser(authentication);

        return executeIdempotent(
            user,
            IdempotencyOperation.DEPOSIT,
            idempotencyKey,
            req,
            () -> processDeposit(user, req)
        );
    }

    private LedgerTransaction processDeposit(
        User user,
        DepositRequest req
    ) {
        validateAmount(req.getAmount());

        BankAccount account = getOwnedAccountForUpdate(
            req.getAccountId(),
            user.getCustomer().getId()
        );

        LedgerTransaction savedTransaction;

        try {
            validateAccountActive(account);
            limitService.enforceLimits(
                account,
                TransactionLimitType.DEPOSIT,
                req.getAmount()
            );

            savedTransaction = saveTransaction(
                LedgerTransactionType.DEPOSIT,
                "Internal Deposit"
            );

            saveEntry(
                savedTransaction,
                account,
                LedgerEntryType.CREDIT,
                req.getAmount()
            );

            account.setBalance(account.getBalance().add(req.getAmount()));
        } catch (RuntimeException ex) {
            recordFailedAttempt(
                account.getId(),
                LedgerTransactionType.DEPOSIT,
                req.getAmount(),
                ex
            );
            throw ex;
        }

        fraudDetectionService.evaluate(
            savedTransaction,
            account,
            req.getAmount(),
            null
        );

        return savedTransaction;
    }

    @Transactional
    public LedgerTransactionResponse withdraw(
        Authentication authentication,
        String idempotencyKey,
        WithdrawalRequest req
    ) {
        User user = authService.getCurrentUser(authentication);

        return executeIdempotent(
            user,
            IdempotencyOperation.WITHDRAWAL,
            idempotencyKey,
            req,
            () -> processWithdraw(user, req)
        );
    }

    private LedgerTransaction processWithdraw(
        User user,
        WithdrawalRequest req
    ) {
        validateAmount(req.getAmount());

        BankAccount account = getOwnedAccountForUpdate(
            req.getAccountId(),
            user.getCustomer().getId()
        );

        LedgerTransaction savedTransaction;

        try {
            validateAccountActive(account);
            validateSufficientFunds(account, req.getAmount());
            limitService.enforceLimits(
                account,
                TransactionLimitType.WITHDRAWAL,
                req.getAmount()
            );

            savedTransaction = saveTransaction(
                LedgerTransactionType.WITHDRAWAL,
                "Internal Withdrawal"
            );

            saveEntry(
                savedTransaction,
                account,
                LedgerEntryType.DEBIT,
                req.getAmount()
            );

            account.setBalance(
                account.getBalance().subtract(req.getAmount())
            );
        } catch (RuntimeException ex) {
            recordFailedAttempt(
                account.getId(),
                LedgerTransactionType.WITHDRAWAL,
                req.getAmount(),
                ex
            );
            throw ex;
        }

        fraudDetectionService.evaluate(
            savedTransaction,
            account,
            req.getAmount(),
            null
        );

        return savedTransaction;
    }

    @Transactional
    public LedgerTransactionResponse transfer(
        Authentication authentication,
        String idempotencyKey,
        TransferRequest req
    ) {
        User user = authService.getCurrentUser(authentication);

        return executeIdempotent(
            user,
            IdempotencyOperation.TRANSFER,
            idempotencyKey,
            req,
            () -> processTransfer(user, req)
        );
    }

    private LedgerTransaction processTransfer(
        User user,
        TransferRequest req
    ) {
        validateAmount(req.getAmount());

        if (req.getAccountId().equals(req.getRecipientAccountId())) {
            throw new SelfTransferNotAllowedException(req.getAccountId());
        }

        UUID customerId = user.getCustomer().getId();

        BankAccount userAccount;
        BankAccount recipientAccount;

        if (req.getAccountId().compareTo(req.getRecipientAccountId()) < 0) {
            userAccount = getOwnedAccountForUpdate(
                req.getAccountId(),
                customerId
            );
            recipientAccount = getAccountForUpdate(req.getRecipientAccountId());
        } else {
            recipientAccount = getAccountForUpdate(req.getRecipientAccountId());
            userAccount = getOwnedAccountForUpdate(
                req.getAccountId(),
                customerId
            );
        }

        LedgerTransaction savedTransaction;

        try {
            validateAccountActive(userAccount);
            validateAccountActive(recipientAccount);
            validateSufficientFunds(userAccount, req.getAmount());
            limitService.enforceLimits(
                userAccount,
                TransactionLimitType.TRANSFER,
                req.getAmount()
            );

            UUID referenceNumber = UUID.randomUUID();

            savedTransaction = saveTransaction(
                referenceNumber,
                LedgerTransactionType.TRANSFER,
                "Internal Transfer"
            );

            saveEntry(
                savedTransaction,
                userAccount,
                LedgerEntryType.DEBIT,
                req.getAmount()
            );

            saveEntry(
                savedTransaction,
                recipientAccount,
                LedgerEntryType.CREDIT,
                req.getAmount()
            );

            FundTransfer fundTransfer = fundTransferMapper.toEntity(
                referenceNumber,
                userAccount,
                recipientAccount,
                savedTransaction,
                req.getAmount(),
                FundTransferStatus.COMPLETED
            );
            fundTransferRepository.save(fundTransfer);

            userAccount.setBalance(
                userAccount.getBalance().subtract(req.getAmount())
            );
            recipientAccount.setBalance(
                recipientAccount.getBalance().add(req.getAmount())
            );
        } catch (RuntimeException ex) {
            recordFailedAttempt(
                userAccount.getId(),
                LedgerTransactionType.TRANSFER,
                req.getAmount(),
                ex
            );
            throw ex;
        }

        fraudDetectionService.evaluate(
            savedTransaction,
            userAccount,
            req.getAmount(),
            recipientAccount
        );

        return savedTransaction;
    }

    public Page<LedgerTransaction> getCustomerTransactions(
        Authentication authentication,
        TransactionSearchRequest req
    ) {
        User user = authService.getCurrentUser(authentication);

        Specification<LedgerTransaction> spec =
            (root, query, cb) -> cb.conjunction();

        if (req.getType() != null) {
            spec = spec.and(
                TransactionSpecification.hasType(req.getType())
            );
        }

        if (req.getStatus() != null) {
            spec = spec.and(
                TransactionSpecification.hasStatus(req.getStatus())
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

        return transactionRepository.findCustomerTransactions(
            user.getCustomer().getId(),
            spec,
            pageable
        );
    }


    // Helpers

    private LedgerTransactionResponse executeIdempotent(
        User user,
        IdempotencyOperation operation,
        String idempotencyKey,
        Object request,
        Supplier<LedgerTransaction> action
    ) {
        String requestHash = idempotencyService.generateHash(request);

        IdempotencyKey record = idempotencyService.reserve(
            user.getId(),
            operation.name(),
            idempotencyKey,
            requestHash
        );

        if (record.getStatus() == IdempotencyStatus.COMPLETED) {
            return idempotencyService.getCachedResponse(
                record,
                LedgerTransactionResponse.class
            );
        }

        LedgerTransaction transaction = action.get();

        transactionRepository.flush();

        LedgerTransactionResponse response =
            transactionMapper.toResponse(transaction);

        idempotencyService.complete(
            record,
            response,
            CREATED_STATUS,
            transaction.getId()
        );

        return response;
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException();
        }
    }

    private void validateAccountActive(BankAccount account) {
        if (account.getStatus() != BankAccountStatus.ACTIVE) {
            throw new BankAccountNotActiveException(
                account.getId(),
                account.getStatus().name()
            );
        }
    }

    private void validateSufficientFunds(
        BankAccount account,
        BigDecimal amount
    ) {
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException(
                account.getId(),
                account.getBalance(),
                amount
            );
        }
    }

    private BankAccount getOwnedAccountForUpdate(
        UUID accountId,
        UUID customerId
    ) {
        return accountRepository
            .findByIdAndCustomerIdForUpdate(accountId, customerId)
            .orElseThrow(() -> new BankAccountNotFoundException(accountId));
    }

    private BankAccount getAccountForUpdate(UUID accountId) {
        return accountRepository
            .findByIdForUpdate(accountId)
            .orElseThrow(() -> new BankAccountNotFoundException(accountId));
    }

    private LedgerTransaction saveTransaction(
        LedgerTransactionType type,
        String description
    ) {
        return saveTransaction(
            UUID.randomUUID(),
            type,
            description
        );
    }

    private LedgerTransaction saveTransaction(
        UUID referenceNumber,
        LedgerTransactionType type,
        String description
    ) {
        LedgerTransaction transaction = transactionMapper.toEntity(
            referenceNumber,
            type,
            LedgerTransactionStatus.POSTED,
            description
        );

        return transactionRepository.save(transaction);
    }

    private LedgerEntry saveEntry(
        LedgerTransaction transaction,
        BankAccount account,
        LedgerEntryType type,
        BigDecimal amount
    ) {
        LedgerEntry entry = entryMapper.toEntity(
            transaction,
            account,
            type,
            amount
        );

        LedgerEntry savedEntry = entryRepository.save(entry);
        transaction.addEntry(savedEntry);

        return savedEntry;
    }

    private void recordFailedAttempt(
        UUID accountId,
        LedgerTransactionType type,
        BigDecimal amount,
        RuntimeException ex
    ) {
        String reason = ex.getMessage();

        if (TransactionSynchronizationManager.isSynchronizationActive()) {
            TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void afterCompletion(int status) {
                        if (status != STATUS_ROLLED_BACK) {
                            return;
                        }

                        try {
                            fraudDetectionService.recordFailedAttempt(
                                accountId,
                                type,
                                amount,
                                reason
                            );
                        } catch (RuntimeException ignored) {
                        }
                    }
                }
            );

            return;
        }

        try {
            fraudDetectionService.recordFailedAttempt(
                accountId,
                type,
                amount,
                reason
            );
        } catch (RuntimeException ignored) {
        }
    }
}
