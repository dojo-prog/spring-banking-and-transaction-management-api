INSERT INTO fraud_rules (
    name,
    description,
    type,
    threshold
)
VALUES (
    'Large Transaction Detection',
    'Flags transactions whose amount meets or exceeds the configured monetary threshold.',
    'LARGE_TRANSACTION',
    50000.00
);

INSERT INTO fraud_rules (
    name,
    description,
    type,
    threshold
)
VALUES (
    'Rapid Transaction Detection',
    'Flags accounts that perform an unusually high number of transactions within a short period.',
    'RAPID_TRANSACTIONS',
    5
);

INSERT INTO fraud_rules (
    name,
    description,
    type,
    threshold
)
VALUES (
    'Frequent Withdrawal Detection',
    'Flags accounts that perform an unusually high number of withdrawals within a defined period.',
    'FREQUENT_WITHDRAWALS',
    5
);

INSERT INTO fraud_rules (
    name,
    description,
    type,
    threshold
)
VALUES (
    'Failed Transaction Attempts',
    'Flags accounts with repeated failed transaction attempts that may indicate suspicious activity.',
    'FAILED_ATTEMPTS',
    3
);

INSERT INTO fraud_rules (
    name,
    description,
    type,
    threshold
)
VALUES (
    'Flagged Recipient Detection',
    'Flags transfers involving recipients identified as suspicious or previously associated with fraudulent activity.',
    'FLAGGED_RECIPIENT',
    1
);