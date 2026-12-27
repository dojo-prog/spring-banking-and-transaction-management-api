package com.doj0.bank_management_api.security.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.security.user.entity.UserRole;
import com.doj0.bank_management_api.security.user.entity.UserRoleId;

public interface UserRoleRepository 
    extends JpaRepository<UserRole, UserRoleId> {
}
