ALTER TABLE fraud_rules
DROP CONSTRAINT chk_fraud_rule_type;

ALTER TABLE fraud_rules
ADD CONSTRAINT chk_fraud_rule_type
    CHECK (type IN (
            'LARGE_TRANSACTION',
            'RAPID_TRANSACTIONS', 
            'FREQUENT_WITHDRAWALS',
            'FAILED_ATTEMPTS',
            'FLAGGED_RECIPIENT'
        )); 
