package com.doj0.bank_management_api.security.permission.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.security.permission.entity.Permission;
import com.doj0.bank_management_api.security.permission.repository.PermissionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminPermissionService {

    private final PermissionRepository permissionRepository;

    public List<Permission> getAllPermissions() {
        return permissionRepository.findAll();    
    }
}
