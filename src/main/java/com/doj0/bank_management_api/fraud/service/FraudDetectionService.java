package com.doj0.bank_management_api.fraud.service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.repository.BankAccountRepository;
import com.doj0.bank_management_api.fraud.entity.FailedTransactionAttempt;
import com.doj0.bank_management_api.fraud.entity.FraudAlert;
import com.doj0.bank_management_api.fraud.entity.FraudRule;
import com.doj0.bank_management_api.fraud.enums.FraudAlertStatus;
import com.doj0.bank_management_api.fraud.enums.FraudRiskLevel;
import com.doj0.bank_management_api.fraud.enums.FraudRuleType;
import com.doj0.bank_management_api.fraud.repository.FailedTransactionAttemptRepository;
import com.doj0.bank_management_api.fraud.repository.FraudAlertRepository;
import com.doj0.bank_management_api.fraud.repository.FraudRuleRepository;
import com.doj0.bank_management_api.transaction.entity.LedgerTransaction;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionStatus;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionType;
import com.doj0.bank_management_api.transaction.mappers.LedgerTransactionMapper;
import com.doj0.bank_management_api.transaction.repository.LedgerTransactionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FraudDetectionService {

    private static final Duration RAPID_TRANSACTION_WINDOW =
        Duration.ofMinutes(10);

    private static final Duration FREQUENT_WITHDRAWAL_WINDOW =
        Duration.ofHours(24);

    private static final Duration FAILED_ATTEMPT_WINDOW =
        Duration.ofHours(24);

    private static final Set<FraudAlertStatus> SUSPICIOUS_ALERT_STATUSES =
        Set.of(
            FraudAlertStatus.OPEN,
            FraudAlertStatus.UNDER_REVIEW,
            FraudAlertStatus.CONFIRMED
        );

    private final FraudRuleRepository fraudRuleRepository;
    private final FraudAlertRepository fraudAlertRepository;
    private final FailedTransactionAttemptRepository attemptRepository;
    private final LedgerTransactionRepository transactionRepository;
    private final BankAccountRepository accountRepository;
    private final LedgerTransactionMapper transactionMapper;

    @Transactional
    public void evaluate(
        LedgerTransaction transaction,
        BankAccount account,
        BigDecimal amount,
        BankAccount recipientAccount
    ) {
        Instant now = Instant.now();

        for (FraudRule rule : fraudRuleRepository.findByEnabledTrue()) {
            switch (rule.getType()) {
                case LARGE_TRANSACTION -> {
                    if (amount.compareTo(rule.getThreshold()) >= 0) {
                        createAlert(
                            rule,
                            account,
                            transaction,
                            FraudRiskLevel.HIGH,
                            "Large transaction detected: amount " + amount
                                + " meets or exceeds threshold "
                                + rule.getThreshold() + "."
                        );
                    }
                }

                case RAPID_TRANSACTIONS -> {
                    long count = transactionRepository
                        .countRecentTransactionsForAccount(
                            account.getId(),
                            now.minus(RAPID_TRANSACTION_WINDOW)
                        );

                    if (thresholdReached(count, rule.getThreshold())) {
                        createAlert(
                            rule,
                            account,
                            transaction,
                            FraudRiskLevel.HIGH,
                            "Rapid transactions detected: " + count
                                + " transactions within "
                                + RAPID_TRANSACTION_WINDOW.toMinutes()
                                + " minutes."
                        );
                    }
                }

                case FREQUENT_WITHDRAWALS -> {
                    if (transaction.getType()
                        != LedgerTransactionType.WITHDRAWAL) {
                        continue;
                    }

                    long count = transactionRepository
                        .countRecentTransactionsForAccountByType(
                            account.getId(),
                            LedgerTransactionType.WITHDRAWAL,
                            now.minus(FREQUENT_WITHDRAWAL_WINDOW)
                        );

                    if (thresholdReached(count, rule.getThreshold())) {
                        createAlert(
                            rule,
                            account,
                            transaction,
                            FraudRiskLevel.MEDIUM,
                            "Frequent withdrawals detected: " + count
                                + " withdrawals within "
                                + FREQUENT_WITHDRAWAL_WINDOW.toHours()
                                + " hours."
                        );
                    }
                }

                case FAILED_ATTEMPTS -> {
                }

                case FLAGGED_RECIPIENT -> {
                    if (transaction.getType()
                        != LedgerTransactionType.TRANSFER
                        || recipientAccount == null) {
                        continue;
                    }

                    long count = fraudAlertRepository
                        .countByAccountIdAndStatusIn(
                            recipientAccount.getId(),
                            SUSPICIOUS_ALERT_STATUSES
                        );

                    if (thresholdReached(count, rule.getThreshold())) {
                        createAlert(
                            rule,
                            account,
                            transaction,
                            FraudRiskLevel.CRITICAL,
                            "Flagged recipient detected: account "
                                + recipientAccount.getAccountNumber()
                                + " has " + count + " suspicious alerts."
                        );
                    }
                }
            }
        }
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void recordFailedAttempt(
        UUID accountId,
        LedgerTransactionType type,
        BigDecimal amount,
        String failureReason
    ) {
        BankAccount account = accountRepository.findById(accountId)
            .orElse(null);

        if (account == null) {
            return;
        }

        String reason = failureReason == null || failureReason.isBlank()
            ? "Transaction failed"
            : failureReason;

        LedgerTransaction failedTransaction = transactionMapper.toEntity(
            UUID.randomUUID(),
            type,
            LedgerTransactionStatus.FAILED,
            reason
        );

        failedTransaction = transactionRepository.save(failedTransaction);

        FailedTransactionAttempt attempt = new FailedTransactionAttempt();
        attempt.setAccount(account);
        attempt.setTransaction(failedTransaction);
        attempt.setType(type);
        attempt.setAmount(amount);
        attempt.setFailureReason(reason);

        attemptRepository.save(attempt);

        for (FraudRule rule : fraudRuleRepository
            .findByTypeAndEnabledTrue(FraudRuleType.FAILED_ATTEMPTS)) {
            long count = attemptRepository
                .countByAccountIdAndCreatedAtGreaterThanEqual(
                    account.getId(),
                    Instant.now().minus(FAILED_ATTEMPT_WINDOW)
                );

            if (thresholdReached(count, rule.getThreshold())) {
                createAlert(
                    rule,
                    account,
                    failedTransaction,
                    FraudRiskLevel.HIGH,
                    "Failed transaction attempts detected: " + count
                        + " attempts within "
                        + FAILED_ATTEMPT_WINDOW.toHours()
                        + " hours."
                );
            }
        }
    }

    
    // Helpers

    private void createAlert(
        FraudRule rule,
        BankAccount account,
        LedgerTransaction transaction,
        FraudRiskLevel riskLevel,
        String description
    ) {
        boolean exists = fraudAlertRepository
            .existsByAccountIdAndTransactionIdAndFraudRuleId(
                account.getId(),
                transaction.getId(),
                rule.getId()
            );

        if (exists) {
            return;
        }

        FraudAlert alert = new FraudAlert();
        alert.setAccount(account);
        alert.setTransaction(transaction);
        alert.setFraudRule(rule);
        alert.setRiskLevel(riskLevel);
        alert.setStatus(FraudAlertStatus.OPEN);
        alert.setDescription(description);

        fraudAlertRepository.save(alert);
    }

    private boolean thresholdReached(
        long count,
        BigDecimal threshold
    ) {
        return BigDecimal.valueOf(count).compareTo(threshold) >= 0;
    }
}
