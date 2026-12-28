package com.doj0.bank_management_api.transfer.dto.request;

import com.doj0.bank_management_api.transfer.enums.FundTransferStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTransferStatus {

    @NotNull(message = "New status is required")
    private FundTransferStatus newStatus;
}
