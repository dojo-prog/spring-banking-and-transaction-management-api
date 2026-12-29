package com.doj0.bank_management_api.account.controller;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.account.dto.response.BankAccountResponse;
import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.mappers.BankAccountMapper;
import com.doj0.bank_management_api.account.service.BankAccountService;
import com.doj0.bank_management_api.common.dto.response.ApiResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class BankAccountController {

    private final BankAccountService accountService;
    private final BankAccountMapper accountMapper;

    @PreAuthorize("hasRole('CUSTOMER') and hasAuthority('ACCOUNT_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<List<BankAccountResponse>>>
        getCustomerAccounts(
            Authentication authentication
        ) {
        List<BankAccountResponse> accounts = accountService
            .getCustomerAccounts(authentication)
            .stream()
            .map(accountMapper::toResponse)
            .collect(Collectors.toList());

        return ResponseEntity.ok(
            ApiResponse.success(
                "Customer accounts retrieved successfully",
                accounts
            )
        );
    }

    @PreAuthorize("hasRole('CUSTOMER') and hasAuthority('ACCOUNT_READ')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BankAccountResponse>>
        getCustomerAccountById(
            Authentication authentication,
            @PathVariable UUID id
        ) {
        BankAccount account = accountService
            .getCustomerAccountByID(authentication, id);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Bank account retrieved successfully",
                accountMapper.toResponse(account)
            )
        );
    }

    @PreAuthorize("hasRole('CUSTOMER') and hasAuthority('ACCOUNT_CREATE')")
    @PostMapping
    public ResponseEntity<ApiResponse<BankAccountResponse>>
        createAccount(
            Authentication authentication
        ) {
        BankAccount account = accountService
            .createAccount(authentication);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success(
                "Bank account created successfully",
                accountMapper.toResponse(account)
            ));
    }
}
