package com.doj0.bank_management_api.security.user.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.security.user.entity.User;

public interface UserRepository 
    extends JpaRepository<User, UUID> {

    Optional<User> findByUsername();

    Optional<User> findByEmail();

}
