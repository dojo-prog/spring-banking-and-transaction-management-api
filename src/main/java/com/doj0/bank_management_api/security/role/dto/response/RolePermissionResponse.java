package com.doj0.bank_management_api.security.role.dto.response;

import com.doj0.bank_management_api.security.permission.dto.reference.PermissionReference;
import com.doj0.bank_management_api.security.role.dto.reference.RoleReference;

public record RolePermissionResponse(
    RoleReference role,
    PermissionReference permission
) {}
