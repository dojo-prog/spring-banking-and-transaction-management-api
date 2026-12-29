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
import com.doj0.bank_management_api.security.role.dto.request.AddUserRoleRequest;
import com.doj0.bank_management_api.security.role.dto.request.RemoveUserRoleRequest;
import com.doj0.bank_management_api.security.role.service.AdminUserRoleService;
import com.doj0.bank_management_api.security.user.dto.response.UserRoleResponse;
import com.doj0.bank_management_api.security.user.entity.UserRole;
import com.doj0.bank_management_api.security.user.mappers.UserRoleMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin/roles")
@RequiredArgsConstructor
public class AdminUserRoleController {

    private final AdminUserRoleService adminUserRoleService;
    private final UserRoleMapper userRoleMapper;

    @PreAuthorize("hasAuthority('USER_ROLE_ASSIGN')")
    @PostMapping("/{id}/users")
    public ResponseEntity<ApiResponse<UserRoleResponse>>
        addUserRole(
            @PathVariable UUID id,
            @Valid @RequestBody AddUserRoleRequest req
        ) {
        UserRole userRole = adminUserRoleService
            .addUserRole(id, req);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success(
                "Role assigned to user successfully",
                userRoleMapper.toResponse(userRole)
            ));
    }

    @PreAuthorize("hasAuthority('USER_ROLE_REVOKE')")
    @DeleteMapping("/{id}/users")
    public ResponseEntity<ApiResponse<Void>>
        removeUserRole(
            @PathVariable UUID id,
            @Valid @RequestBody RemoveUserRoleRequest req
        ) {
        adminUserRoleService.removeUserRole(id, req);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Role removed from user successfully"
            )
        );
    }
}
