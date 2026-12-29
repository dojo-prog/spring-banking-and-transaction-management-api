package com.doj0.bank_management_api.security.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.customer.dto.request.RegisterCustomerRequest;
import com.doj0.bank_management_api.customer.dto.response.CustomerResponse;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.customer.mappers.CustomerMapper;
import com.doj0.bank_management_api.customer.service.CustomerService;
import com.doj0.bank_management_api.security.auth.dto.request.LoginRequest;
import com.doj0.bank_management_api.security.auth.dto.request.RefreshTokenRequest;
import com.doj0.bank_management_api.security.auth.dto.response.AuthResponse;
import com.doj0.bank_management_api.security.auth.dto.response.TokenResponse;
import com.doj0.bank_management_api.security.auth.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final CustomerService customerService;
    private final CustomerMapper customerMapper;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<CustomerResponse>> register(
        @Valid @RequestBody RegisterCustomerRequest req
    ) {
        Customer customer = customerService.register(req);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success(
                "Customer registered successfully",
                customerMapper.toResponse(customer)
            ));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
        @Valid @RequestBody LoginRequest req
    ) {
        return ResponseEntity.ok(
            ApiResponse.success(
                "Login successful",
                authService.login(req)
            )
        );
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<TokenResponse>> refresh(
        @Valid @RequestBody RefreshTokenRequest req
    ) {
        return ResponseEntity.ok(
            ApiResponse.success(
                "Token refreshed successfully",
                authService.refresh(req)
            )
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(
        @Valid @RequestBody RefreshTokenRequest req
    ) {
        authService.logout(req);

        return ResponseEntity.ok(
            ApiResponse.success("Logged out successfully")
        );
    }
}
