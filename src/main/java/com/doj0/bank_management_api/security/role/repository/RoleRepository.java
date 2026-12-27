package com.doj0.bank_management_api.security.role.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.security.role.entity.Role;

public interface RoleRepository 
    extends JpaRepository<Role, UUID> {
}
