package com.doj0.bank_management_api.security.permission.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.security.permission.entity.Permission;

public interface PermissionRepository 
    extends JpaRepository<Permission, UUID> {
}
