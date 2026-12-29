package com.doj0.bank_management_api.account.controller;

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

import com.doj0.bank_management_api.account.dto.request.BankAccountSearchRequest;
import com.doj0.bank_management_api.account.dto.request.UpdateAccountStatusRequest;
import com.doj0.bank_management_api.account.dto.response.BankAccountResponse;
import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.mappers.BankAccountMapper;
import com.doj0.bank_management_api.account.service.AdminBankAccountService;
import com.doj0.bank_management_api.common.dto.response.ApiResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin/accounts")
@RequiredArgsConstructor
public class AdminBankAccountController {

    private final AdminBankAccountService adminBankAccountService;
    private final BankAccountMapper accountMapper;

    @PreAuthorize("hasAuthority('ACCOUNT_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<BankAccountResponse>>>
        getAccounts(
            @ModelAttribute BankAccountSearchRequest req
        ) {
        Page<BankAccountResponse> accounts = adminBankAccountService
            .getAccounts(req)
            .map(accountMapper::toResponse);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Bank accounts retrieved successfully",
                accounts
            )
        );
    }

    @PreAuthorize("hasAuthority('ACCOUNT_READ')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BankAccountResponse>>
        getAccountById(
            @PathVariable UUID id
        ) {
        BankAccount account = adminBankAccountService
            .getAccountById(id);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Bank account retrieved successfully",
                accountMapper.toResponse(account)
            )
        );
    }

    @PreAuthorize("hasAnyAuthority('ACCOUNT_UPDATE', 'ACCOUNT_FREEZE', 'ACCOUNT_UNFREEZE', 'ACCOUNT_CLOSE')")
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<BankAccountResponse>>
        updateAccountStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateAccountStatusRequest req
        ) {
        BankAccount account = adminBankAccountService
            .updateAccountStatus(id, req);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Bank account status updated successfully",
                accountMapper.toResponse(account)
            )
        );
    }
}
