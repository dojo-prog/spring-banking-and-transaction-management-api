package com.doj0.bank_management_api.idempotency.service;

import java.security.MessageDigest;
import java.time.Duration;
import java.time.Instant;
import java.util.HexFormat;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.common.exception.custom.idempotency.IdempotencyKeyConflictException;
import com.doj0.bank_management_api.common.exception.custom.idempotency.InvalidIdempotencyKeyException;
import com.doj0.bank_management_api.idempotency.entity.IdempotencyKey;
import com.doj0.bank_management_api.idempotency.enums.IdempotencyStatus;
import com.doj0.bank_management_api.idempotency.repository.IdempotencyKeyRepository;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class IdempotencyService {

    private static final Duration KEY_TTL = Duration.ofHours(24);
    private static final int MAX_KEY_LENGTH = 255;

    private final IdempotencyKeyRepository repository;
    private final ObjectMapper objectMapper;

    public Optional<IdempotencyKey> findExisting(
        UUID userId,
        String operation,
        String key
    ) {
        return repository.findByUserIdAndOperationAndIdempotencyKey(
            userId,
            operation,
            key
        );
    }

    public void validateRequest(
        IdempotencyKey existing,
        String requestHash
    ) {
        if (!existing.getRequestHash().equals(requestHash)) {
            throw new IdempotencyKeyConflictException();
        }
    }

    public String generateHash(Object request) {
        try {
            byte[] json = objectMapper.writeValueAsBytes(request);

            byte[] hash = MessageDigest
                .getInstance("SHA-256")
                .digest(json);

            return HexFormat.of().formatHex(hash);

        } catch (Exception e) {
            throw new IllegalStateException(
                "Failed to generate request hash", e
            );
        }
    }

    public String serializeResponse(Object response) {
        try {
            return objectMapper.writeValueAsString(response);
        } catch (Exception ex) {
            throw new IllegalStateException(
                "Failed to serialize idempotency response", ex
            );
        }
    }

    public IdempotencyKey reserve(
        UUID userId,
        String operation,
        String key,
        String requestHash
    ) {
        validateKey(key);

        Instant now = Instant.now();
        Instant expiresAt = now.plus(KEY_TTL);

        repository.insertIfAbsent(
            userId,
            operation,
            key,
            requestHash,
            expiresAt
        );

        IdempotencyKey record = repository
            .findByUserIdAndOperationAndIdempotencyKey(
                userId,
                operation,
                key
            )
            .orElseThrow();

        if (record.getExpiresAt().isBefore(now)) {
            repository.delete(record);
            repository.flush();

            repository.insertIfAbsent(
                userId,
                operation,
                key,
                requestHash,
                expiresAt
            );

            record = repository
                .findByUserIdAndOperationAndIdempotencyKey(
                    userId,
                    operation,
                    key
                )
                .orElseThrow();
        }

        validateRequest(record, requestHash);

        return record;
    }

    private void validateKey(String key) {
        if (key == null || key.isBlank()) {
            throw new InvalidIdempotencyKeyException(
                "Idempotency-Key header is required."
            );
        }

        if (key.length() > MAX_KEY_LENGTH) {
            throw new InvalidIdempotencyKeyException(
                "Idempotency-Key must not exceed "
                    + MAX_KEY_LENGTH + " characters."
            );
        }
    }

    public <T> T getCachedResponse(
        IdempotencyKey record,
        Class<T> responseType
    ) {
        try {
            return objectMapper.readValue(
                record.getResponseBody(),
                responseType
            );
        } catch (Exception ex) {
            throw new IllegalStateException(
                "Failed to deserialize cached response", ex
            );
        }
    }

    public void complete(
        IdempotencyKey record,
        Object response,
        Integer status,
        UUID resourceId
    ) {
        record.setResponseBody(serializeResponse(response));
        record.setResponseStatus(status);
        record.setResourceId(resourceId);
        record.setStatus(IdempotencyStatus.COMPLETED);

        repository.save(record);
    }
}