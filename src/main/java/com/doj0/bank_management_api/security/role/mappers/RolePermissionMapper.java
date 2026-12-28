package com.doj0.bank_management_api.security.role.mappers;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.security.permission.entity.Permission;
import com.doj0.bank_management_api.security.permission.mappers.PermissionMapper;
import com.doj0.bank_management_api.security.role.dto.response.RolePermissionResponse;
import com.doj0.bank_management_api.security.role.entity.Role;
import com.doj0.bank_management_api.security.role.entity.RolePermission;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class RolePermissionMapper {

    private final RoleMapper roleMapper;
    private final PermissionMapper permissionMapper;

    public RolePermission toEntity(Role role, Permission permission) {
        RolePermission entity = new RolePermission();
        entity.setRole(role);
        entity.setPermission(permission);
        return entity;
    }

    public RolePermissionResponse toResponse(RolePermission entity) {
        if (entity == null) {
            return null;
        }

        return new RolePermissionResponse(
            roleMapper.toReference(entity.getRole()),
            permissionMapper.toReference(entity.getPermission())
        );
    }
}
