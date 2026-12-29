ALTER TABLE fraud_alerts
ADD COLUMN reviewer_id UUID
    REFERENCES users(id)
    ON DELETE SET NULL;

CREATE INDEX idx_fraud_alerts_reviewer_id
    ON fraud_alerts (reviewer_id);
