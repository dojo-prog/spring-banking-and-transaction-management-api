package com.doj0.bank_management_api.idempotency.service;

import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.idempotency.entity.IdempotencyKey;
import com.doj0.bank_management_api.idempotency.repository.IdempotencyKeyRepository;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class IdempotencyService {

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
            throw new IllegalArgumentException(
                "Requests does not match"
            );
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
}