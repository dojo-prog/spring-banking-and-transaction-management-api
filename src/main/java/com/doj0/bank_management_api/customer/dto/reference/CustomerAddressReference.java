package com.doj0.bank_management_api.customer.dto.reference;

import java.util.UUID;

public record CustomerAddressReference(
    UUID id,
    String addressLine,
    String barangay,
    String city,
    String province,
    String region
) {}
