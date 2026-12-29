package com.doj0.bank_management_api.transaction.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.transaction.dto.request.EntrySearchRequest;
import com.doj0.bank_management_api.transaction.dto.response.LedgerEntryResponse;
import com.doj0.bank_management_api.transaction.mappers.LedgerEntryMapper;
import com.doj0.bank_management_api.transaction.service.EntryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/entries")
@RequiredArgsConstructor
public class EntryController {

    private final EntryService entryService;
    private final LedgerEntryMapper entryMapper;

    @PreAuthorize("hasRole('CUSTOMER') and hasAuthority('LEDGER_ENTRY_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<LedgerEntryResponse>>>
        getCustomerEntries(
            Authentication authentication,
            @ModelAttribute EntrySearchRequest req
        ) {
        Page<LedgerEntryResponse> entries = entryService
            .getCustomerEntries(authentication, req)
            .map(entryMapper::toResponse);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Entries retrieved successfully",
                entries
            )
        );
    }
}
