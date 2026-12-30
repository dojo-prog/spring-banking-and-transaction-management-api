package com.doj0.bank_management_api.security.user.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doj0.bank_management_api.security.user.entity.User;

public interface UserRepository 
    extends JpaRepository<User, UUID>,
    JpaSpecificationExecutor<User> {

    Optional<User> findByUsername(String username);

    @EntityGraph(attributePaths = {
        "customer",
        "userRoles",
        "userRoles.role",
        "userRoles.role.rolePermissions",
        "userRoles.role.rolePermissions.permission"
    })
    @Query("SELECT u FROM User u WHERE u.username = :username")
    Optional<User> findWithAuthoritiesByUsername(@Param("username") String username);

    Optional<User> findByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String username);

}
