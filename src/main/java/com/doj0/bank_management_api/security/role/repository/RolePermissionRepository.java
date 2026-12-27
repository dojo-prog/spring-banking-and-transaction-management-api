package com.doj0.bank_management_api.security.role.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.security.role.entity.RolePermission;
import com.doj0.bank_management_api.security.role.entity.RolePermissionId;

public interface RolePermissionRepository 
    extends JpaRepository<RolePermission, RolePermissionId> {
}
