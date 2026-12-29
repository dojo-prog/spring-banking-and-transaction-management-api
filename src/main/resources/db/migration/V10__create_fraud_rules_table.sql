CREATE TABLE fraud_rules (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    name VARCHAR(150) NOT NULL, 
    description TEXT NOT NULL,
    type VARCHAR(30) NOT NULL, 
    threshold NUMERIC(19, 4) NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT true, 

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),


    CONSTRAINT uk_fraud_rule_type
        UNIQUE (type), 

    CONSTRAINT chk_fraud_rule_threshold
        CHECK (threshold >= 0),

    CONSTRAINT chk_fraud_rule_type
        CHECK (type IN (
            'LARGE_TRANSACTION',
            'RAPID_TRANSACTIONS', 
            'FREQUENT_WITHDRAWALS',
            'FAILED_ATTEMPTS',
            'FLAGGED_RECIPIENT'
        )) 
);