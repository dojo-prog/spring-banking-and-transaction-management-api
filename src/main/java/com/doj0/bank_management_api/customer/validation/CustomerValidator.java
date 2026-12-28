package com.doj0.bank_management_api.customer.validation;

import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.common.exception.custom.customer.InvalidCustomerStatusTransitionException;
import com.doj0.bank_management_api.customer.enums.CustomerStatus;

@Component
public class CustomerValidator {

    private static final Map<CustomerStatus, Set<CustomerStatus>> ALLOWED_TRANSITIONS = Map.of(
        CustomerStatus.PENDING_VERIFICATION, Set.of(
            CustomerStatus.ACTIVE,
            CustomerStatus.CLOSED
        ),
        CustomerStatus.ACTIVE, Set.of(
            CustomerStatus.SUSPENDED,
            CustomerStatus.CLOSED
        ),
        CustomerStatus.SUSPENDED, Set.of(
            CustomerStatus.ACTIVE,
            CustomerStatus.CLOSED
        ),
        CustomerStatus.CLOSED, Set.of()
    );

    public static void validateStatusTransition(
        CustomerStatus current,
        CustomerStatus target
    ) {
        if (current == null || target == null
            || !ALLOWED_TRANSITIONS.getOrDefault(current, Set.of())
                .contains(target)) {
            throw new InvalidCustomerStatusTransitionException(
                String.valueOf(current),
                String.valueOf(target)
            );
        }
    }
}
