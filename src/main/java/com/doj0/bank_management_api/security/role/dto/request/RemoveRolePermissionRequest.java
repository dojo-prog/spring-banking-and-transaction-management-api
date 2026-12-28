package com.doj0.bank_management_api.security.role.dto.request;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RemoveRolePermissionRequest {

    @NotNull(message = "Permission ID is required")
    private UUID permissionId;
}
