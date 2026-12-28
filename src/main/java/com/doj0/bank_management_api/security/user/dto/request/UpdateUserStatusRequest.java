package com.doj0.bank_management_api.security.user.dto.request;

import com.doj0.bank_management_api.security.user.enums.UserStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserStatusRequest {

    @NotNull(message = "New status is required")
    private UserStatus newStatus;
}
