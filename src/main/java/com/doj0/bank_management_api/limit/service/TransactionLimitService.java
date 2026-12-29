package com.doj0.bank_management_api.limit.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.common.exception.custom.limit.TransactionLimitNotFoundException;
import com.doj0.bank_management_api.limit.dto.request.UpdateTransactionLimitRequest;
import com.doj0.bank_management_api.limit.entity.TransactionLimit;
import com.doj0.bank_management_api.limit.enums.TransactionLimitPeriod;
import com.doj0.bank_management_api.limit.enums.TransactionLimitType;
import com.doj0.bank_management_api.limit.repository.TransactionLimitRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionLimitService {

    private static final Map<TransactionLimitPeriod, BigDecimal> DEFAULT_LIMITS =
        Map.of(
            TransactionLimitPeriod.PER_TRANSACTION,
            new BigDecimal("10000000"),
            TransactionLimitPeriod.DAILY,
            new BigDecimal("50000000"),
            TransactionLimitPeriod.WEEKLY,
            new BigDecimal("250000000"),
            TransactionLimitPeriod.MONTHLY,
            new BigDecimal("1000000000")
        );

    private final TransactionLimitRepository limitRepository;

    @Transactional
    public List<TransactionLimit> initializeLimits(BankAccount account) {
        List<TransactionLimit> limits = new ArrayList<>();

        for (TransactionLimitType type : TransactionLimitType.values()) {
            for (TransactionLimitPeriod period : TransactionLimitPeriod.values()) {
                TransactionLimit limit = new TransactionLimit();
                limit.setAccount(account);
                limit.setType(type);
                limit.setPeriod(period);
                limit.setLimitAmount(DEFAULT_LIMITS.get(period));
                limit.setEnabled(true);

                limits.add(limit);
            }
        }

        return limitRepository.saveAll(account, limits);
    }

    @Transactional
    public TransactionLimit updateTransactionLimit(
        UpdateTransactionLimitRequest req
    ) {
        TransactionLimit limit = limitRepository
            .findByAccountIdAndTypeAndPeriod(
                req.getAccountId(),
                req.getType(),
                req.getPeriod()
            )
            .orElseThrow(() ->
                new TransactionLimitNotFoundException(req.getAccountId())
            );

        limit.setLimitAmount(req.getLimitAmount());
        limit.setEnabled(req.isEnabled());

        return limitRepository.save(limit);
    }
}
