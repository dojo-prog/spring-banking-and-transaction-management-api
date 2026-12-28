package com.doj0.bank_management_api.account.dto.request;

import com.doj0.bank_management_api.account.enums.BankAccountStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateAccountStatusRequest {

    @NotNull(message = "New status is required")
    private BankAccountStatus newStatus;
}
