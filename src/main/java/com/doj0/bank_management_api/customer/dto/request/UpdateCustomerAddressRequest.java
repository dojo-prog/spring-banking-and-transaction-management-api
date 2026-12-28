package com.doj0.bank_management_api.customer.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCustomerAddressRequest {

    @NotBlank(message = "Address line is required")
    private String addressLine;

    @NotBlank(message = "Barangay is required")
    @Size(max = 150, message = "Barangay must be at most 150 characters")
    private String barangay;

    @NotBlank(message = "City is required")
    @Size(max = 150, message = "City must be at most 150 characters")
    private String city;

    @NotBlank(message = "Province is required")
    @Size(max = 150, message = "Province must be at most 150 characters")
    private String province;

    @NotBlank(message = "Region is required")
    @Size(max = 150, message = "Region must be at most 150 characters")
    private String region;
}
