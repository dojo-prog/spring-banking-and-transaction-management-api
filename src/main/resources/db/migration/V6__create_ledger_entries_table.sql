CREATE TABLE ledger_entries (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    transaction_id UUID NOT NULL 
        REFERENCES ledger_transactions(id)
        ON DELETE RESTRICT, 

    account_id UUID NOT NULL 
        REFERENCES bank_accounts(id)
        ON DELETE RESTRICT, 

    type VARCHAR(10) NOT NULL, 
    amount NUMERIC(19, 4) NOT NULL, 

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),


    CONSTRAINT chk_ledger_entry_type
        CHECK (type IN ('DEBIT', 'CREDIT')),

    CONSTRAINT chk_ledger_entry_amount
        CHECK (amount > 0)
);