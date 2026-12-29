CREATE TABLE fund_transfers (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    reference_number UUID NOT NULL,

    sender_account_id UUID NOT NULL 
        REFERENCES bank_accounts(id)
        ON DELETE RESTRICT,

    recipient_account_id UUID NOT NULL 
        REFERENCES bank_accounts(id)
        ON DELETE RESTRICT,

    ledger_transaction_id UUID NOT NULL
        REFERENCES ledger_transactions(id)
        ON DELETE RESTRICT, 

    amount NUMERIC(19, 4) NOT NULL, 
    status VARCHAR(20) NOT NULL, 

    description TEXT,
    failureReason TEXT, 

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    completed_at TIMESTAMPTZ,


    CONSTRAINT uk_fund_transfer_reference_number 
        UNIQUE (reference_number),

    CONSTRAINT uk_fund_transfer_sender_recipient_transaction
        UNIQUE(
            sender_account_id,
            recipient_account_id,
            ledger_transaction_id
        ),

    CONSTRAINT chk_fund_transfer_sender_recipient
        CHECK (sender_account_id <> recipient_account_id),

    CONSTRAINT chk_fund_transfer_amount
        CHECK (amount > 0), 

    CONSTRAINT chk_fund_transfer_status
        CHECK (status IN (
            'PENDING',
            'PROCESSING',
            'COMPLETED',
            'FAILED',
            'REJECTED',
            'CANCELLED',
            'ON_HOLD'
        ))
);