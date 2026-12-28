package com.doj0.bank_management_api.security.role.dto.reference;

import java.util.UUID;

public record RoleReference(
    UUID id,
    String name
) {}
