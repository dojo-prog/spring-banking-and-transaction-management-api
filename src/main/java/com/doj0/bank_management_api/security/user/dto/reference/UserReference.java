package com.doj0.bank_management_api.security.user.dto.reference;

import java.util.UUID;

public record UserReference(
    UUID id,
    String username,
    String email
) {}
