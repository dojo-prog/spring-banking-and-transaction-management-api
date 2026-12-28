package com.doj0.bank_management_api.customer.dto.request;

import com.doj0.bank_management_api.customer.enums.CustomerStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCustomerStatusRequest {

    @NotNull(message = "New status is required")
    private CustomerStatus newStatus;
}
