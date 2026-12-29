package com.doj0.bank_management_api.fraud.validation;

import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.common.exception.custom.fraud.FraudAlertAlreadyResolvedException;
import com.doj0.bank_management_api.common.exception.custom.fraud.InvalidFraudAlertStatusException;
import com.doj0.bank_management_api.fraud.enums.FraudAlertStatus;

@Component
public class FraudAlertValidator {

    private static final Set<FraudAlertStatus> RESOLVED_STATUSES =
        EnumSet.of(
            FraudAlertStatus.CONFIRMED,
            FraudAlertStatus.FALSE_POSITIVE,
            FraudAlertStatus.DISMISSED
        );

    private static final Map<FraudAlertStatus, Set<FraudAlertStatus>>
        ALLOWED_TRANSITIONS = Map.of(
            FraudAlertStatus.OPEN, EnumSet.of(
                FraudAlertStatus.UNDER_REVIEW,
                FraudAlertStatus.CONFIRMED,
                FraudAlertStatus.FALSE_POSITIVE,
                FraudAlertStatus.DISMISSED
            ),
            FraudAlertStatus.UNDER_REVIEW, EnumSet.of(
                FraudAlertStatus.CONFIRMED,
                FraudAlertStatus.FALSE_POSITIVE,
                FraudAlertStatus.DISMISSED
            ),
            FraudAlertStatus.CONFIRMED, EnumSet.noneOf(
                FraudAlertStatus.class
            ),
            FraudAlertStatus.FALSE_POSITIVE, EnumSet.noneOf(
                FraudAlertStatus.class
            ),
            FraudAlertStatus.DISMISSED, EnumSet.noneOf(
                FraudAlertStatus.class
            )
        );

    public static void validateStatusTransition(
        UUID alertId,
        FraudAlertStatus current,
        FraudAlertStatus target
    ) {
        if (current != null && RESOLVED_STATUSES.contains(current)) {
            throw new FraudAlertAlreadyResolvedException(
                alertId,
                current.name()
            );
        }

        if (current == null || target == null
            || !ALLOWED_TRANSITIONS.getOrDefault(current, Set.of())
                .contains(target)) {
            throw new InvalidFraudAlertStatusException(
                String.valueOf(target)
            );
        }
    }
}
