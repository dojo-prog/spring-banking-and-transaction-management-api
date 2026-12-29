package com.doj0.bank_management_api.security.role.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.security.role.dto.response.RoleResponse;
import com.doj0.bank_management_api.security.role.mappers.RoleMapper;
import com.doj0.bank_management_api.security.role.service.AdminRoleService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin/roles")
@RequiredArgsConstructor
public class AdminRoleController {

    private final AdminRoleService adminRoleService;
    private final RoleMapper roleMapper;

    @PreAuthorize("hasAuthority('ROLE_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<List<RoleResponse>>> getAllRoles() {
        List<RoleResponse> roles = adminRoleService
            .getAllRoles()
            .stream()
            .map(roleMapper::toResponse)
            .collect(Collectors.toList());

        return ResponseEntity.ok(
            ApiResponse.success(
                "Roles retrieved successfully",
                roles
            )
        );
    }
}
