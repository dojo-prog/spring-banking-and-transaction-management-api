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
import com.doj0.bank_management_api.transaction.dto.request.EntrySearchRequest;
import com.doj0.bank_management_api.transaction.dto.response.LedgerEntryResponse;
import com.doj0.bank_management_api.transaction.entity.LedgerEntry;
import com.doj0.bank_management_api.transaction.mappers.LedgerEntryMapper;
import com.doj0.bank_management_api.transaction.service.AdminEntryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin/entries")
@RequiredArgsConstructor
public class AdminEntryController {

    private final AdminEntryService adminEntryService;
    private final LedgerEntryMapper entryMapper;

    @PreAuthorize("hasAuthority('LEDGER_ENTRY_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<LedgerEntryResponse>>>
        getEntries(
            @ModelAttribute EntrySearchRequest req
        ) {
        Page<LedgerEntryResponse> entries = adminEntryService
            .getEntries(req)
            .map(entryMapper::toResponse);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Entries retrieved successfully",
                entries
            )
        );
    }

    @PreAuthorize("hasAuthority('LEDGER_ENTRY_READ')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LedgerEntryResponse>>
        getEntryById(
            @PathVariable UUID id
        ) {
        LedgerEntry entry = adminEntryService.getEntryById(id);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Entry retrieved successfully",
                entryMapper.toResponse(entry)
            )
        );
    }
}
