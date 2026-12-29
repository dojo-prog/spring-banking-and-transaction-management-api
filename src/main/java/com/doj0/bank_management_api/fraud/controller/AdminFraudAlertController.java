package com.doj0.bank_management_api.fraud.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.fraud.dto.request.FraudAlertSearchRequest;
import com.doj0.bank_management_api.fraud.dto.request.UpdateFraudAlertStatusRequest;
import com.doj0.bank_management_api.fraud.dto.response.FraudAlertResponse;
import com.doj0.bank_management_api.fraud.entity.FraudAlert;
import com.doj0.bank_management_api.fraud.mappers.FraudAlertMapper;
import com.doj0.bank_management_api.fraud.service.AdminFraudAlertService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin/fraud-alerts")
@RequiredArgsConstructor
public class AdminFraudAlertController {

    private final AdminFraudAlertService adminFraudAlertService;
    private final FraudAlertMapper fraudAlertMapper;

    @PreAuthorize("hasAuthority('FRAUD_ALERT_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<FraudAlertResponse>>>
        getFraudAlerts(
            @ModelAttribute FraudAlertSearchRequest req
        ) {
        Page<FraudAlertResponse> alerts = adminFraudAlertService
            .getFraudAlerts(req)
            .map(fraudAlertMapper::toResponse);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Fraud alerts retrieved successfully",
                alerts
            )
        );
    }

    @PreAuthorize("hasAuthority('FRAUD_ALERT_READ')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FraudAlertResponse>>
        getFraudAlertById(
            @PathVariable UUID id
        ) {
        FraudAlert alert = adminFraudAlertService
            .getFraudAlertById(id);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Fraud alert retrieved successfully",
                fraudAlertMapper.toResponse(alert)
            )
        );
    }

    @PreAuthorize("hasAnyAuthority('FRAUD_ALERT_INVESTIGATE', 'FRAUD_ALERT_RESOLVE')")
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<FraudAlertResponse>>
        updateFraudAlertStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateFraudAlertStatusRequest req,
            Authentication authentication
        ) {
        FraudAlert alert = adminFraudAlertService
            .updateAlertStatus(id, req, authentication);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Fraud alert status updated successfully",
                fraudAlertMapper.toResponse(alert)
            )
        );
    }
}
