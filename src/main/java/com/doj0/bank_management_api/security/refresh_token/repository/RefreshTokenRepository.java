package com.doj0.bank_management_api.security.refresh_token.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.security.refresh_token.entity.RefreshToken;

public interface RefreshTokenRepository 
    extends JpaRepository<RefreshToken, UUID> {

    Optional<RefreshToken> findByTokenHash(String token);
}
