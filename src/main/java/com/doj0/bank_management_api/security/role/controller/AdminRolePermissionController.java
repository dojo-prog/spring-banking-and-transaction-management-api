package com.doj0.bank_management_api.security.role.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.security.role.dto.request.AddRolePermissionRequest;
import com.doj0.bank_management_api.security.role.dto.request.RemoveRolePermissionRequest;
import com.doj0.bank_management_api.security.role.dto.response.RolePermissionResponse;
import com.doj0.bank_management_api.security.role.entity.RolePermission;
import com.doj0.bank_management_api.security.role.mappers.RolePermissionMapper;
import com.doj0.bank_management_api.security.role.service.AdminRolePermissionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin/roles")
@RequiredArgsConstructor
public class AdminRolePermissionController {

    private final AdminRolePermissionService adminRolePermissionService;
    private final RolePermissionMapper rolePermissionMapper;

    @PreAuthorize("hasAuthority('ROLE_PERMISSION_ASSIGN')")
    @PostMapping("/{id}/permissions")
    public ResponseEntity<ApiResponse<RolePermissionResponse>>
        addRolePermission(
            @PathVariable UUID id,
            @Valid @RequestBody AddRolePermissionRequest req
        ) {
        RolePermission rolePermission = adminRolePermissionService
            .addRolePermission(id, req);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success(
                "Permission assigned to role successfully",
                rolePermissionMapper.toResponse(rolePermission)
            ));
    }

    @PreAuthorize("hasAuthority('ROLE_PERMISSION_REVOKE')")
    @DeleteMapping("/{id}/permissions")
    public ResponseEntity<ApiResponse<Void>>
        removeRolePermission(
            @PathVariable UUID id,
            @Valid @RequestBody RemoveRolePermissionRequest req
        ) {
        adminRolePermissionService.removeRolePermission(id, req);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Permission removed from role successfully"
            )
        );
    }
}
