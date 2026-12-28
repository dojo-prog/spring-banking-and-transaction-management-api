package com.doj0.bank_management_api.limit.dto.request;

import java.math.BigDecimal;
import java.util.UUID;

import com.doj0.bank_management_api.limit.enums.TransactionLimitPeriod;
import com.doj0.bank_management_api.limit.enums.TransactionLimitType;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTransactionLimitRequest {

    @NotNull(message = "Account ID is required")
    private UUID accountId;

    @NotNull(message = "Limit type is required")
    private TransactionLimitType type;

    @NotNull(message = "Limit amount is required")
    @PositiveOrZero(message = "Limit amount must be zero or greater")
    private BigDecimal limitAmount;

    @NotNull(message = "Limit period is required")
    private TransactionLimitPeriod period;

    private boolean enabled;
}
