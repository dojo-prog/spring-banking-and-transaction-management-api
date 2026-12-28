package com.doj0.bank_management_api.security.role.dto.response;

import java.time.Instant;
import java.util.UUID;

public record RoleResponse(
    UUID id,
    String name,
    String description,
    Instant createdAt,
    Instant updatedAt
) {}
