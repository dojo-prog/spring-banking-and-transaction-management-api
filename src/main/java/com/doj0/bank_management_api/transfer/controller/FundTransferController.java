package com.doj0.bank_management_api.transfer.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.transfer.dto.request.FundTransferSearchRequest;
import com.doj0.bank_management_api.transfer.dto.response.FundTransferResponse;
import com.doj0.bank_management_api.transfer.entity.FundTransfer;
import com.doj0.bank_management_api.transfer.mappers.FundTransferMapper;
import com.doj0.bank_management_api.transfer.service.FundTransferService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/transfers")
@RequiredArgsConstructor
public class FundTransferController {

    private final FundTransferService fundTransferService;
    private final FundTransferMapper fundTransferMapper;

    @PreAuthorize("hasRole('CUSTOMER') and hasAuthority('TRANSFER_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<FundTransferResponse>>>
        getCustomerTransfers(
            Authentication authentication,
            @ModelAttribute FundTransferSearchRequest req
        ) {
        Page<FundTransferResponse> transfers = fundTransferService
            .getCustomerTransfers(authentication, req)
            .map(fundTransferMapper::toResponse);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Transfers retrieved successfully",
                transfers
            )
        );
    }

    @PreAuthorize("hasRole('CUSTOMER') and hasAuthority('TRANSFER_READ')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FundTransferResponse>>
        getCustomerTransferById(
            Authentication authentication,
            @PathVariable UUID id
        ) {
        FundTransfer transfer = fundTransferService
            .getCustomerTransferById(authentication, id);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Transfer retrieved successfully",
                fundTransferMapper.toResponse(transfer)
            )
        );
    }
}
