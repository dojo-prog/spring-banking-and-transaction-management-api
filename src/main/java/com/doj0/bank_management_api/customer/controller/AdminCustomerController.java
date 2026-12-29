package com.doj0.bank_management_api.customer.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.customer.dto.request.CustomerSearchRequest;
import com.doj0.bank_management_api.customer.dto.request.UpdateCustomerStatusRequest;
import com.doj0.bank_management_api.customer.dto.response.CustomerResponse;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.customer.mappers.CustomerMapper;
import com.doj0.bank_management_api.customer.service.AdminCustomerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin/customers")
@RequiredArgsConstructor
public class AdminCustomerController {

    private final AdminCustomerService adminCustomerService;
    private final CustomerMapper customerMapper;

    @PreAuthorize("hasAuthority('CUSTOMER_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<CustomerResponse>>>
        getCustomers(
            @ModelAttribute CustomerSearchRequest req
        ) {
        Page<CustomerResponse> customers = adminCustomerService
            .getCustomers(req)
            .map(customerMapper::toResponse);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Customers retrieved successfully",
                customers
            )
        );
    }

    @PreAuthorize("hasAuthority('CUSTOMER_READ')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>>
        getCustomerById(
            @PathVariable UUID id
        ) {
        Customer customer = adminCustomerService.getCustomerById(id);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Customer retrieved successfully",
                customerMapper.toResponse(customer)
            )
        );
    }

    @PreAuthorize("hasAnyAuthority('CUSTOMER_UPDATE', 'CUSTOMER_VERIFY', 'CUSTOMER_SUSPEND', 'CUSTOMER_CLOSE')")
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<CustomerResponse>>
        updateCustomerStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateCustomerStatusRequest req
        ) {
        Customer customer = adminCustomerService
            .updateCustomerStatus(id, req);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Customer status updated successfully",
                customerMapper.toResponse(customer)
            )
        );
    }
}
