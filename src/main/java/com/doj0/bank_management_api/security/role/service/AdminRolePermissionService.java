package com.doj0.bank_management_api.security.role.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.common.exception.custom.role.PermissionNotFoundException;
import com.doj0.bank_management_api.common.exception.custom.role.RoleNotFoundException;
import com.doj0.bank_management_api.common.exception.custom.role.RolePermissionAlreadyAssignedException;
import com.doj0.bank_management_api.common.exception.custom.role.RolePermissionNotFoundException;
import com.doj0.bank_management_api.security.permission.entity.Permission;
import com.doj0.bank_management_api.security.permission.repository.PermissionRepository;
import com.doj0.bank_management_api.security.role.dto.request.AddRolePermissionRequest;
import com.doj0.bank_management_api.security.role.dto.request.RemoveRolePermissionRequest;
import com.doj0.bank_management_api.security.role.entity.Role;
import com.doj0.bank_management_api.security.role.entity.RolePermission;
import com.doj0.bank_management_api.security.role.entity.RolePermissionId;
import com.doj0.bank_management_api.security.role.mappers.RolePermissionMapper;
import com.doj0.bank_management_api.security.role.repository.RolePermissionRepository;
import com.doj0.bank_management_api.security.role.repository.RoleRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminRolePermissionService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final RolePermissionRepository rolePermissionRepository;

    private final RolePermissionMapper rolePermissionMapper;

    @Transactional
    public RolePermission addRolePermission(
        UUID id,
        AddRolePermissionRequest req
    ) {
        Role role = roleRepository.findById(id)
            .orElseThrow(() ->
                new RoleNotFoundException(id)
            );

        Permission permission = permissionRepository.findById(
                req.getPermissionId()
            )
            .orElseThrow(() ->
                new PermissionNotFoundException(
                    req.getPermissionId()
                )
            );

        RolePermissionId rolePermissionId = new RolePermissionId(
            role.getId(),
            permission.getId()
        );

        if (rolePermissionRepository.existsById(rolePermissionId)) {
            throw new RolePermissionAlreadyAssignedException(
                role.getName(),
                permission.getName()
            );
        }

        RolePermission saved = rolePermissionRepository.save(
            rolePermissionMapper.toEntity(role, permission)
        );

        role.addRolePermission(saved);
        permission.addRolePermission(saved);

        return saved;
    }

    @Transactional
    public void removeRolePermission(
        UUID id,
        RemoveRolePermissionRequest req
    ) {
        Role role = roleRepository.findById(id)
            .orElseThrow(() ->
                new RoleNotFoundException(id)
            );

        Permission permission = permissionRepository.findById(
                req.getPermissionId()
            )
            .orElseThrow(() ->
                new PermissionNotFoundException(
                    req.getPermissionId()
                )
            );

        RolePermission rp = rolePermissionRepository.findById(
                new RolePermissionId(
                    role.getId(),
                    permission.getId()
                )
            )
            .orElseThrow(() ->
                new RolePermissionNotFoundException(
                    role.getName(),
                    permission.getName()
                )
            );

        role.removeRolePermission(rp);
        permission.removeRolePermission(rp);
        rolePermissionRepository.delete(rp);
    }
}
