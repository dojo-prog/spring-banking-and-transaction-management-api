package com.doj0.bank_management_api.account.dto.reference;

import java.util.UUID;

public record BankAccountReference(
    UUID id,
    String accountNumber
) {}
