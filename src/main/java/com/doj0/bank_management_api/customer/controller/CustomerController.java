package com.doj0.bank_management_api.customer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.customer.dto.request.UpdateCustomerAddressRequest;
import com.doj0.bank_management_api.customer.dto.response.CustomerAddressResponse;
import com.doj0.bank_management_api.customer.entity.CustomerAddress;
import com.doj0.bank_management_api.customer.mappers.CustomerAddressMapper;
import com.doj0.bank_management_api.customer.service.CustomerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;
    private final CustomerAddressMapper customerAddressMapper;

    @PreAuthorize("hasRole('CUSTOMER')")
    @PatchMapping("/me/address")
    public ResponseEntity<ApiResponse<CustomerAddressResponse>>
        updateAddress(
            Authentication authentication,
            @Valid @RequestBody UpdateCustomerAddressRequest req
        ) {
        CustomerAddress address = customerService
            .updateCustomerAddress(authentication, req);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Customer address updated successfully",
                customerAddressMapper.toResponse(address)
            )
        );
    }
}
