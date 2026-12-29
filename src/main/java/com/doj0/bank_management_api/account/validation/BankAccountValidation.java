package com.doj0.bank_management_api.account.validation;

import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.account.enums.BankAccountStatus;
import com.doj0.bank_management_api.common.exception.custom.account.InvalidBankAccountStatusTransitionException;

@Component
public class BankAccountValidation {

    private static final Map<BankAccountStatus, Set<BankAccountStatus>> ALLOWED_TRANSITIONS = Map.of(
        BankAccountStatus.PENDING, Set.of(
            BankAccountStatus.ACTIVE,
            BankAccountStatus.CLOSED
        ),
        BankAccountStatus.ACTIVE, Set.of(
            BankAccountStatus.FROZEN,
            BankAccountStatus.CLOSED
        ),
        BankAccountStatus.FROZEN, Set.of(
            BankAccountStatus.ACTIVE,
            BankAccountStatus.CLOSED
        ),
        BankAccountStatus.CLOSED, Set.of()
    );

    public static void validateStatusTransition(
        BankAccountStatus current,
        BankAccountStatus target
    ) {
        if (current == null || target == null
            || !ALLOWED_TRANSITIONS.getOrDefault(current, Set.of())
                .contains(target)) {
            throw new InvalidBankAccountStatusTransitionException(
                String.valueOf(current),
                String.valueOf(target)
            );
        }
    }
}
