package com.doj0.bank_management_api.customer.dto.response;

import java.util.UUID;

public record CustomerAddressResponse(
    UUID id,
    String addressLine,
    String barangay,
    String city,
    String province,
    String region
) {}
