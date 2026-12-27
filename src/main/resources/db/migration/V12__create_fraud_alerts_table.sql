CREATE TABLE fraud_alerts (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    account_id UUID NOT NULL
        REFERENCES bank_accounts(id)
        ON DELETE RESTRICT, 

    transaction_id UUID NOT NULL
        REFERENCES ledger_transactions(id)
        ON DELETE RESTRICT, 

    fraud_rule_id UUID NOT NULL
        REFERENCES fraud_rules(id)
        ON DELETE RESTRICT,

    risk_level VARCHAR(15) NOT NULL, 
    status VARCHAR(20) NOT NULL DEFAULT 'OPEN',
    description TEXT NOT NULL, 

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    reviewed_at TIMESTAMPTZ,
    

    CONSTRAINT uk_fraud_alert 
        UNIQUE (
            account_id, 
            transaction_id, 
            fraud_rule_id
        ),
    
    CONSTRAINT chk_fraud_alert_risk_level
        CHECK (risk_level IN (
            'LOW',
            'MEDIUM',
            'HIGH',
            'CRITICAL'
        )),

    CONSTRAINT chk_fraud_alert_status
        CHECK (status IN (
            'OPEN',
            'UNDER_REVIEW',
            'CONFIRMED',
            'FALSE_POSITIVE',
            'DISMISSED'
        ))
);