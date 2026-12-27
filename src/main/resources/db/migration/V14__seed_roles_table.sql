INSERT INTO roles (name, description)
VALUES
    (
        'ADMIN',
        'Manages system users, roles, permissions, and system configurations.'
    ),
    (
        'CUSTOMER',
        'Accesses personal bank accounts, performs authorized transactions, and views account statements and transaction history.'
    ),
    (
        'BANK_TELLER',
        'Assists customers with banking services, processes deposits and withdrawals, and manages customer account requests.'
    ),
    (
        'BANK_MANAGER',
        'Supervises banking operations, approves exceptional transactions, manages account restrictions, and oversees teller activities.'
    ),
    (
        'FRAUD_ANALYST',
        'Monitors suspicious transactions, investigates fraud alerts, and manages fraud investigation outcomes.'
    ),
    (
        'AUDITOR',
        'Has read-only access to financial records, transaction histories, ledger entries, and audit logs for auditing purposes.'
    );