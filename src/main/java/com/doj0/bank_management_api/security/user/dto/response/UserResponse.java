package com.doj0.bank_management_api.security.user.dto.response;

import java.time.Instant;
import java.util.UUID;

import com.doj0.bank_management_api.customer.dto.reference.CustomerReference;
import com.doj0.bank_management_api.security.user.enums.UserStatus;

public record UserResponse(
    UUID id,
    CustomerReference customer,
    String username,
    String email,
    UserStatus status,
    Instant createdAt,
    Instant updatedAt
) {}
