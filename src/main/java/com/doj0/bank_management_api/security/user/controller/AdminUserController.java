package com.doj0.bank_management_api.security.user.controller;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.bank_management_api.common.dto.response.ApiResponse;
import com.doj0.bank_management_api.security.role.dto.response.RoleResponse;
import com.doj0.bank_management_api.security.role.mappers.RoleMapper;
import com.doj0.bank_management_api.security.user.dto.request.RegisterUserRequest;
import com.doj0.bank_management_api.security.user.dto.request.UpdateUserStatusRequest;
import com.doj0.bank_management_api.security.user.dto.request.UserSearchRequest;
import com.doj0.bank_management_api.security.user.dto.response.UserResponse;
import com.doj0.bank_management_api.security.user.entity.User;
import com.doj0.bank_management_api.security.user.mappers.UserMapper;
import com.doj0.bank_management_api.security.user.service.AdminUserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final AdminUserService adminUserService;
    private final UserMapper userMapper;
    private final RoleMapper roleMapper;

    @PreAuthorize("hasAuthority('USER_READ')")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<UserResponse>>>
        getUsers(
            @ModelAttribute UserSearchRequest req
        ) {
        Page<UserResponse> users = adminUserService
            .getUsers(req)
            .map(userMapper::toResponse);

        return ResponseEntity.ok(
            ApiResponse.success(
                "Users retrieved successfully",
                users
            )
        );
    }

    @PreAuthorize("hasAuthority('USER_READ')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>>
        getUserById(
            @PathVariable UUID id
        ) {
        User user = adminUserService.getUserById(id);

        return ResponseEntity.ok(
            ApiResponse.success(
                "User retrieved successfully",
                userMapper.toResponse(user)
            )
        );
    }

    @PreAuthorize("hasAuthority('USER_CREATE')")
    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>>
        registerUser(
            @Valid @RequestBody RegisterUserRequest req
        ) {
        User user = adminUserService.registerUser(req);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success(
                "User registered successfully",
                userMapper.toResponse(user)
            ));
    }

    @PreAuthorize("hasAnyAuthority('USER_UPDATE', 'USER_DISABLE', 'USER_ENABLE')")
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<UserResponse>>
        updateUserStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateUserStatusRequest req
        ) {
        User user = adminUserService.updateUserStatus(id, req);

        return ResponseEntity.ok(
            ApiResponse.success(
                "User status updated successfully",
                userMapper.toResponse(user)
            )
        );
    }

    @PreAuthorize("hasAuthority('USER_READ')")
    @GetMapping("/{id}/roles")
    public ResponseEntity<ApiResponse<List<RoleResponse>>>
        getUserRoles(
            @PathVariable UUID id
        ) {
        List<RoleResponse> roles = adminUserService
            .getUserRoles(id)
            .stream()
            .map(roleMapper::toResponse)
            .collect(Collectors.toList());

        return ResponseEntity.ok(
            ApiResponse.success(
                "User roles retrieved successfully",
                roles
            )
        );
    }
}
