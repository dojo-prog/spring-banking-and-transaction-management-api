CREATE TABLE bank_accounts (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    account_number VARCHAR(150) NOT NULL, 

    customer_id UUID NOT NULL REFERENCES customers(id)
        ON DELETE RESTRICT, 

    balance NUMERIC(19, 4) NOT NULL DEFAULT 0, 

    status VARCHAR(20) NOT NULL DEFAULT 'PENDING', 
    
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),


    CONSTRAINT uk_bank_account_number 
        UNIQUE (account_number), 

    CONSTRAINT chk_bank_account_status
        CHECK (status IN (
            'PENDING',
            'ACTIVE',
            'FROZEN', 
            'CLOSED'
        ))
);