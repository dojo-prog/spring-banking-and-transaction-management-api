package com.doj0.bank_management_api.limit.service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.common.exception.custom.limit.TransactionLimitExceededException;
import com.doj0.bank_management_api.common.exception.custom.limit.TransactionLimitNotFoundException;
import com.doj0.bank_management_api.limit.dto.request.UpdateTransactionLimitRequest;
import com.doj0.bank_management_api.limit.entity.TransactionLimit;
import com.doj0.bank_management_api.limit.entity.TransactionLimitUsage;
import com.doj0.bank_management_api.limit.enums.TransactionLimitPeriod;
import com.doj0.bank_management_api.limit.enums.TransactionLimitType;
import com.doj0.bank_management_api.limit.repository.TransactionLimitRepository;
import com.doj0.bank_management_api.limit.repository.TransactionLimitUsageRepository;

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
    private final TransactionLimitUsageRepository usageRepository;

    @Transactional
    public List<TransactionLimit> initializeLimits(BankAccount account) {
        List<TransactionLimit> limits = new ArrayList<>();

        for (TransactionLimitType type : TransactionLimitType.values()) {
            for (TransactionLimitPeriod period : TransactionLimitPeriod.values()) {
                limits.add(buildDefaultLimit(account, type, period));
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

    @Transactional
    public void enforceLimits(
        BankAccount account,
        TransactionLimitType type,
        BigDecimal amount
    ) {
        List<TransactionLimit> limits = ensureLimits(account, type);
        Instant now = Instant.now();

        List<TransactionLimitUsage> pendingUsages = new ArrayList<>();

        for (TransactionLimit limit : limits) {
            if (!limit.isEnabled()) {
                continue;
            }

            // Per-transaction validation
            if (limit.getPeriod() == TransactionLimitPeriod.PER_TRANSACTION) {
                if (amount.compareTo(limit.getLimitAmount()) > 0) {
                    throw new TransactionLimitExceededException(
                        account.getId(),
                        type.name(),
                        limit.getPeriod().name(),
                        limit.getLimitAmount(),
                        amount
                    );
                }

                continue;
            }

            Instant periodStart = resolvePeriodStart(limit.getPeriod(), now);

            TransactionLimitUsage usage = usageRepository
                .findByLimitIdAndPeriodStart(limit.getId(), periodStart)
                .orElse(null);

            BigDecimal used = usage != null
                ? usage.getAmountUsed()
                : BigDecimal.ZERO;

            BigDecimal projected = used.add(amount);

            if (projected.compareTo(limit.getLimitAmount()) > 0) {
                throw new TransactionLimitExceededException(
                    account.getId(),
                    type.name(),
                    limit.getPeriod().name(),
                    limit.getLimitAmount(),
                    projected
                );
            }

            if (usage == null) {
                usage = new TransactionLimitUsage();
                usage.setLimit(limit);
                usage.setPeriodStart(periodStart);
            }

            usage.setAmountUsed(projected);

            pendingUsages.add(usage);
        }

        usageRepository.saveAll(pendingUsages);
    }


    // Helpers 

    /*
        Lazily persists/inserts account's missing limits 
    */
    private List<TransactionLimit> ensureLimits(
        BankAccount account,
        TransactionLimitType type
    ) {
        List<TransactionLimit> limits = new ArrayList<>(
            limitRepository.findByAccountIdAndType(account.getId(), type)
        );

        Set<TransactionLimitPeriod> existingPeriods =
            EnumSet.noneOf(TransactionLimitPeriod.class);

        for (TransactionLimit limit : limits) {
            existingPeriods.add(limit.getPeriod());
        }

        List<TransactionLimit> missing = new ArrayList<>();

        for (TransactionLimitPeriod period : TransactionLimitPeriod.values()) {
            if (!existingPeriods.contains(period)) {
                missing.add(buildDefaultLimit(account, type, period));
            }
        }

        if (!missing.isEmpty()) {
            limits.addAll(limitRepository.saveAll(account, missing));
        }

        return limits;
    }

    private TransactionLimit buildDefaultLimit(
        BankAccount account,
        TransactionLimitType type,
        TransactionLimitPeriod period
    ) {
        TransactionLimit limit = new TransactionLimit();
        limit.setAccount(account);
        limit.setType(type);
        limit.setPeriod(period);
        limit.setLimitAmount(DEFAULT_LIMITS.get(period));
        limit.setEnabled(true);

        return limit;
    }

    private Instant resolvePeriodStart(
        TransactionLimitPeriod period,
        Instant now
    ) {
        LocalDate date = now.atZone(ZoneOffset.UTC).toLocalDate();

        LocalDate startDate = switch (period) {
            case DAILY -> date;
            case WEEKLY -> date.with(
                TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)
            );
            case MONTHLY -> date.withDayOfMonth(1);
            case PER_TRANSACTION -> throw new IllegalArgumentException(
                "PER_TRANSACTION does not have a period start"
            );
        };

        return startDate.atStartOfDay(ZoneOffset.UTC).toInstant();
    }
}
