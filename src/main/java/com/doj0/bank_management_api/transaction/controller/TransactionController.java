package com.doj0.bank_management_api.transaction.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.transaction.dto.request.DepositRequest;
import com.doj0.bank_management_api.transaction.dto.request.TransactionSearchRequest;
import com.doj0.bank_management_api.transaction.dto.request.TransferRequest;
import com.doj0.bank_management_api.transaction.dto.request.WithdrawalRequest;
import com.doj0.bank_management_api.transaction.dto.response.LedgerTransactionResponse;
import com.doj0.bank_management_api.transaction.mappers.LedgerTransactionMapper;
import com.doj0.bank_management_api.transaction.service.TransactionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;
    private final LedgerTransactionMapper transactionMapper;

    @PreAuthorize("hasRole('CUSTOMER') and hasAuthority('DEPOSIT_CREATE')")
    @PostMapping("/deposit")
    public ResponseEntity<ApiResponse<LedgerTransactionResponse>>
        deposit(
            Authentication authentication,
            @RequestHeader("Idempotency-Key") String idempotencyKey,
            @Valid @RequestBody DepositRequest req
        ) {
        LedgerTransactionResponse transaction = transactionService
            .deposit(authentication, idempotencyKey, req);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success(
                "Deposit processed successfully",
                transaction
            ));
    }

    @PreAuthorize("hasRole('CUSTOMER') and hasAuthority('WITHDRAWAL_CREATE')")
    @PostMapping("/withdraw")
    public ResponseEntity<ApiResponse<LedgerTransactionResponse>>
        withdraw(
            Authentication authentication,
            @RequestHeader("Idempotency-Key") String idempotencyKey,
            @Valid @RequestBody WithdrawalRequest req
        ) {
        LedgerTransactionResponse transaction = transactionService
            .withdraw(authentication, idempotencyKey, req);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success(
                "Withdrawal processed successfully",
                transaction
            ));
    }

    @PreAuthorize("hasRole('CUSTOMER') and hasAuthority('TRANSFER_CREATE')")
    @PostMapping("/transfer")
    public ResponseEntity<ApiResponse<LedgerTransactionResponse>>
        transfer(
            Authentication authentication,
            @RequestHeader("Idempotency-Key") String idempotencyKey,
            @Valid @RequestBody TransferRequest req
        ) {
        LedgerTransactionResponse transaction = transactionService
            .transfer(authentication, idempotencyKey, req);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success(
                "Transfer processed successfully",
                transaction
            ));
    }

    @PreAuthorize("hasRole('CUSTOMER') and hasAuthority('TRANSACTION_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<LedgerTransactionResponse>>>
        getCustomerTransactions(
            Authentication authentication,
            @ModelAttribute TransactionSearchRequest req
        ) {
        Page<LedgerTransactionResponse> transactions =
            transactionService
                .getCustomerTransactions(authentication, req)
                .map(transactionMapper::toResponse);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Transactions retrieved successfully",
                transactions
            )
        );
    }
}
