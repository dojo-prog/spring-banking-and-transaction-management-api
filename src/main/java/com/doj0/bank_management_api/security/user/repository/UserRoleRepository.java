package com.doj0.bank_management_api.security.user.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doj0.bank_management_api.security.role.entity.Role;
import com.doj0.bank_management_api.security.user.entity.UserRole;
import com.doj0.bank_management_api.security.user.entity.UserRoleId;

public interface UserRoleRepository 
    extends JpaRepository<UserRole, UserRoleId> {

    @Query("""
        SELECT ur.role 
        FROM UserRole ur
        WHERE ur.user.id = :userId
    """)
    List<Role> findUserRoles(
        @Param("userId") UUID userId
    );

    Optional<UserRole> findById(UserRoleId userRoleId);

    boolean existsById(UserRoleId userRoleId);
}
