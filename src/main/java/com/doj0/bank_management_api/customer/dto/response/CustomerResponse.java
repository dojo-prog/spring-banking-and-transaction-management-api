package com.doj0.bank_management_api.customer.dto.response;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

import com.doj0.bank_management_api.customer.dto.reference.CustomerAddressReference;
import com.doj0.bank_management_api.customer.enums.CustomerStatus;
import com.doj0.bank_management_api.security.user.dto.reference.UserReference;

public record CustomerResponse(
    UUID id,
    String customerNumber,
    String firstName,
    String lastName,
    String email,
    String phoneNumber,
    LocalDate dateOfBirth,
    CustomerAddressReference address,
    CustomerStatus status,
    UserReference user,
    Instant createdAt,
    Instant updatedAt
) {}
