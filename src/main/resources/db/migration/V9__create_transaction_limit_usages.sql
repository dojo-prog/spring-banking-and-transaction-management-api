CREATE TABLE transaction_limit_usages (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    limit_id UUID NOT NULL
        REFERENCES transaction_limits(id)
        ON DELETE RESTRICT, 

    period_start TIMESTAMPTZ NOT NULL,
    amount_used NUMERIC(19, 4) NOT NULL, 

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),

    CONSTRAINT uq_transaction_limit_usage_limit_period
        UNIQUE (limit_id, period_start),

    CONSTRAINT chk_transaction_limit_usage_amount_used
        CHECK (amount_used > 0)
);