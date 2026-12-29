CREATE TABLE failed_transaction_attempts (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    account_id UUID NOT NULL
        REFERENCES bank_accounts(id)
        ON DELETE RESTRICT,

    transaction_id UUID NOT NULL
        REFERENCES ledger_transactions(id)
        ON DELETE RESTRICT,

    type VARCHAR(20) NOT NULL,
    amount NUMERIC(19, 4) NOT NULL,
    failure_reason TEXT NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),

    CONSTRAINT chk_failed_transaction_attempt_type
        CHECK (type IN (
            'DEPOSIT',
            'WITHDRAWAL',
            'TRANSFER',
            'REVERSAL'
        )),

    CONSTRAINT chk_failed_transaction_attempt_amount
        CHECK (amount > 0)
);

CREATE INDEX idx_failed_transaction_attempts_account_created_at
    ON failed_transaction_attempts (account_id, created_at);
