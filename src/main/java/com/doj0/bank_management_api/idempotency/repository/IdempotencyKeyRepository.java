package com.doj0.bank_management_api.idempotency.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.idempotency.entity.IdempotencyKey;

public interface IdempotencyKeyRepository
    extends JpaRepository<IdempotencyKey, UUID> {

    Optional<IdempotencyKey> findByUserIdAndOperationAndIdempotencyKey(
        UUID userId,
        String operation,
        String idempotencyKey
    );
}