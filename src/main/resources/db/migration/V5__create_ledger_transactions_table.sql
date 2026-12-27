CREATE TABLE ledger_transactions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    reference_number UUID NOT NULL, 

    type VARCHAR(20) NOT NULL, 
    status VARCHAR(20) NOT NULL,
    description TEXT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    posted_at TIMESTAMPTZ,


    CONSTRAINT uk_ledger_transaction_reference_number
        UNIQUE (reference_number),

    CONSTRAINT chk_ledger_transaction_type
        CHECK (type IN (
            'DEPOSIT',
            'WITHDRAWAL',
            'TRANSFER',
            'REVERSAL'
        )),

    CONSTRAINT chk_ledger_transaction_status
        CHECK (status IN (
            'PENDING',
            'POSTED',
            'FAILED',
            'REVERSED'
        ))
);