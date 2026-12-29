package com.doj0.bank_management_api.fraud.dto.request;

import com.doj0.bank_management_api.fraud.enums.FraudAlertStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateFraudAlertStatusRequest {

    @NotNull(message = "New status is required")
    private FraudAlertStatus newStatus;
}
