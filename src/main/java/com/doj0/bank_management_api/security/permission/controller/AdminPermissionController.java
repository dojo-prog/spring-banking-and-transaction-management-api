package com.doj0.bank_management_api.security.permission.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.security.permission.dto.response.PermissionResponse;
import com.doj0.bank_management_api.security.permission.mappers.PermissionMapper;
import com.doj0.bank_management_api.security.permission.service.AdminPermissionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin/permissions")
@RequiredArgsConstructor
public class AdminPermissionController {

    private final AdminPermissionService adminPermissionService;
    private final PermissionMapper permissionMapper;

    @PreAuthorize("hasAuthority('PERMISSION_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<List<PermissionResponse>>>
        getAllPermissions() {
        List<PermissionResponse> permissions = adminPermissionService
            .getAllPermissions()
            .stream()
            .map(permissionMapper::toResponse)
            .collect(Collectors.toList());

        return ResponseEntity.ok(
            ApiResponse.success(
                "Permissions retrieved successfully",
                permissions
            )
        );
    }
}
