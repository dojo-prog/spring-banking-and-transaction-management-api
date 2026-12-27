CREATE TABLE transaction_limits (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    account_id UUID NOT NULL 
        REFERENCES bank_accounts(id)
        ON DELETE RESTRICT, 

    type VARCHAR(20) NOT NULL, 
    limit_amount NUMERIC(19, 4) NOT NULL, 
    period VARCHAR(20) NOT NULL, 
    enabled BOOLEAN NOT NULL DEFAULT true, 

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),


    CONSTRAINT uk_transaction_limit_account_type_period
        UNIQUE (account_id, type, period),

    CONSTRAINT chk_transaction_limit_type 
        CHECK (type IN ('DEPOSIT', 'WITHDRAWAL', 'TRANSFER')),

    CONSTRAINT chk_transaction_limit_amount
        CHECK (limit_amount >= 0),

    CONSTRAINT chk_transaction_limit_period
        CHECK (period IN (
            'PER_TRANSACTION',
            'DAILY',
            'WEEKLY',
            'MONTHLY'
        ))
);