CREATE TABLE idempotency_keys (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    user_id UUID NOT NULL
        REFERENCES users(id)
        ON DELETE RESTRICT,

    operation VARCHAR(100) NOT NULL,
    idempotency_key VARCHAR(255) NOT NULL,

    request_hash VARCHAR(64) NOT NULL,

    status VARCHAR(20) NOT NULL DEFAULT 'IN_PROGRESS',

    response_status INTEGER,
    response_body TEXT,

    resource_id UUID,

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    expires_at TIMESTAMPTZ NOT NULL,

    CONSTRAINT uk_idempotency_user_operation_key
        UNIQUE (user_id, operation, idempotency_key),

    CONSTRAINT chk_idempotency_status
        CHECK (status IN (
            'IN_PROGRESS',
            'COMPLETED'
        )),

    CONSTRAINT chk_idempotency_response
        CHECK (
            (status = 'IN_PROGRESS'
                AND response_status IS NULL)
            OR
            (status = 'COMPLETED'
                AND response_status IS NOT NULL)
        )
);

CREATE INDEX idx_idempotency_expires_at
    ON idempotency_keys(expires_at);