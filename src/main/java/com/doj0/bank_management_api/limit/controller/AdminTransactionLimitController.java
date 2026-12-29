package com.doj0.bank_management_api.limit.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.limit.dto.request.TransactionLimitSearchRequest;
import com.doj0.bank_management_api.limit.dto.request.UpdateTransactionLimitRequest;
import com.doj0.bank_management_api.limit.dto.response.TransactionLimitResponse;
import com.doj0.bank_management_api.limit.entity.TransactionLimit;
import com.doj0.bank_management_api.limit.mappers.TransactionLimitMapper;
import com.doj0.bank_management_api.limit.service.AdminTransactionLimitService;
import com.doj0.bank_management_api.limit.service.TransactionLimitService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin/transaction-limits")
@RequiredArgsConstructor
public class AdminTransactionLimitController {

    private final AdminTransactionLimitService adminTransactionLimitService;
    private final TransactionLimitService transactionLimitService;
    private final TransactionLimitMapper transactionLimitMapper;

    @PreAuthorize("hasAuthority('TRANSACTION_LIMIT_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<TransactionLimitResponse>>>
        getTransactionLimits(
            @ModelAttribute TransactionLimitSearchRequest req
        ) {
        Page<TransactionLimitResponse> limits =
            adminTransactionLimitService
                .getTransactionLimits(req)
                .map(transactionLimitMapper::toResponse);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Transaction limits retrieved successfully",
                limits
            )
        );
    }

    @PreAuthorize("hasAuthority('TRANSACTION_LIMIT_READ')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TransactionLimitResponse>>
        getTransactionLimitById(
            @PathVariable UUID id
        ) {
        TransactionLimit limit = adminTransactionLimitService
            .getTransactionLimitById(id);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Transaction limit retrieved successfully",
                transactionLimitMapper.toResponse(limit)
            )
        );
    }

    @PreAuthorize("hasAuthority('TRANSACTION_LIMIT_UPDATE')")
    @PutMapping
    public ResponseEntity<ApiResponse<TransactionLimitResponse>>
        updateTransactionLimit(
            @Valid @RequestBody UpdateTransactionLimitRequest req
        ) {
        TransactionLimit limit = transactionLimitService
            .updateTransactionLimit(req);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Transaction limit updated successfully",
                transactionLimitMapper.toResponse(limit)
            )
        );
    }
}
