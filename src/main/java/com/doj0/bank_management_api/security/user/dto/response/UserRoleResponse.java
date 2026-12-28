package com.doj0.bank_management_api.security.user.dto.response;

import com.doj0.bank_management_api.security.role.dto.reference.RoleReference;
import com.doj0.bank_management_api.security.user.dto.reference.UserReference;

public record UserRoleResponse(
    UserReference user,
    RoleReference role
) {}
