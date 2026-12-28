package com.doj0.bank_management_api.customer.dto.reference;

import java.util.UUID;

public record CustomerReference(
    UUID id,
    String customerNumber,
    String firstName,
    String lastName,
    String email
) {}
