package com.doj0.bank_management_api.idempotency.repository;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doj0.bank_management_api.idempotency.entity.IdempotencyKey;

public interface IdempotencyKeyRepository
    extends JpaRepository<IdempotencyKey, UUID> {

    Optional<IdempotencyKey> findByUserIdAndOperationAndIdempotencyKey(
        UUID userId,
        String operation,
        String idempotencyKey
    );

    @Modifying
    @Query(value = """
        INSERT INTO idempotency_keys (
            user_id,
            operation,
            idempotency_key,
            request_hash,
            expires_at
        )
        VALUES (
            :userId,
            :operation,
            :key,
            :requestHash,
            :expiresAt
        )
        ON CONFLICT (user_id, operation, idempotency_key)
        DO NOTHING
        """, nativeQuery = true)
    int insertIfAbsent(
        @Param("userId") UUID userId,
        @Param("operation") String operation,
        @Param("key") String key,
        @Param("requestHash") String requestHash,
        @Param("expiresAt") Instant expiresAt
    );
}