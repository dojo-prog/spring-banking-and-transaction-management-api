package com.doj0.bank_management_api.transaction.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.transaction.dto.request.TransactionSearchRequest;
import com.doj0.bank_management_api.transaction.dto.response.LedgerTransactionResponse;
import com.doj0.bank_management_api.transaction.entity.LedgerTransaction;
import com.doj0.bank_management_api.transaction.mappers.LedgerTransactionMapper;
import com.doj0.bank_management_api.transaction.service.AdminTransactionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin/transactions")
@RequiredArgsConstructor
public class AdminTransactionController {

    private final AdminTransactionService adminTransactionService;
    private final LedgerTransactionMapper transactionMapper;

    @PreAuthorize("hasAuthority('LEDGER_TRANSACTION_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<LedgerTransactionResponse>>>
        getLedgerTransactions(
            @ModelAttribute TransactionSearchRequest req
        ) {
        Page<LedgerTransactionResponse> transactions =
            adminTransactionService
                .getLedgerTransactions(req)
                .map(transactionMapper::toResponse);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Transactions retrieved successfully",
                transactions
            )
        );
    }

    @PreAuthorize("hasAuthority('LEDGER_TRANSACTION_READ')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LedgerTransactionResponse>>
        getLedgerTransactionById(
            @PathVariable UUID id
        ) {
        LedgerTransaction transaction = adminTransactionService
            .getLedgerTransactionById(id);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Transaction retrieved successfully",
                transactionMapper.toResponse(transaction)
            )
        );
    }
}
