package com.doj0.bank_management_api.security.permission.dto.reference;

import java.util.UUID;

public record PermissionReference(
    UUID id,
    String name
) {}
