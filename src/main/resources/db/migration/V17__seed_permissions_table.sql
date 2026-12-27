INSERT INTO permissions (name, description)
VALUES
    -- Customer
    ('CUSTOMER_CREATE', 'Create customer records.'),
    ('CUSTOMER_READ', 'View customer information.'),
    ('CUSTOMER_UPDATE', 'Update customer information.'),
    ('CUSTOMER_VERIFY', 'Approve customer verification.'),
    ('CUSTOMER_SUSPEND', 'Suspend a customer.'),
    ('CUSTOMER_CLOSE', 'Close a customer profile.'),

    -- Bank Account
    ('ACCOUNT_CREATE', 'Open new bank accounts.'),
    ('ACCOUNT_READ', 'View bank account information.'),
    ('ACCOUNT_UPDATE', 'Update account information.'),
    ('ACCOUNT_FREEZE', 'Freeze bank accounts.'),
    ('ACCOUNT_UNFREEZE', 'Unfreeze bank accounts.'),
    ('ACCOUNT_CLOSE', 'Close bank accounts.'),
    ('ACCOUNT_BALANCE_READ', 'View account balances.'),

    -- Deposits
    ('DEPOSIT_CREATE', 'Process deposits.'),
    ('DEPOSIT_READ', 'View deposit records.'),

    -- Withdrawals
    ('WITHDRAWAL_CREATE', 'Process withdrawals.'),
    ('WITHDRAWAL_READ', 'View withdrawal records.'),

    -- Fund Transfers
    ('TRANSFER_CREATE', 'Initiate fund transfers.'),
    ('TRANSFER_READ', 'View transfer records.'),
    ('TRANSFER_CANCEL', 'Cancel eligible pending transfers.'),
    ('TRANSFER_APPROVE', 'Approve transfers requiring manual approval.'),
    ('TRANSFER_REJECT', 'Reject transfers requiring manual approval.'),

    -- Ledger and Transactions
    ('TRANSACTION_READ', 'View financial transaction records.'),
    ('TRANSACTION_REVERSE', 'Initiate a transaction reversal.'),
    ('LEDGER_TRANSACTION_READ', 'View ledger transactions.'),
    ('LEDGER_ENTRY_READ', 'View individual ledger entries.'),

    -- Statements
    ('STATEMENT_READ', 'View account statements.'),
    ('STATEMENT_GENERATE', 'Generate account statements.'),
    ('STATEMENT_DOWNLOAD', 'Download account statements.'),

    -- Transaction Limits
    ('TRANSACTION_LIMIT_CREATE', 'Create transaction limits.'),
    ('TRANSACTION_LIMIT_READ', 'View transaction limits.'),
    ('TRANSACTION_LIMIT_UPDATE', 'Update transaction limits.'),
    ('TRANSACTION_LIMIT_DELETE', 'Remove transaction limits.'),
    ('TRANSACTION_LIMIT_USAGE_READ', 'View transaction limit usage.'),

    -- Fraud Detection Rules
    ('FRAUD_RULE_CREATE', 'Create fraud detection rules.'),
    ('FRAUD_RULE_READ', 'View fraud detection rules.'),
    ('FRAUD_RULE_UPDATE', 'Update fraud detection rules.'),
    ('FRAUD_RULE_DELETE', 'Delete fraud detection rules.'),
    ('FRAUD_RULE_ENABLE', 'Enable fraud detection rules.'),
    ('FRAUD_RULE_DISABLE', 'Disable fraud detection rules.'),

    -- Fraud Alerts
    ('FRAUD_ALERT_READ', 'View fraud alerts.'),
    ('FRAUD_ALERT_INVESTIGATE', 'Investigate suspicious activities.'),
    ('FRAUD_ALERT_RESOLVE', 'Resolve fraud alerts.'),

    -- Users
    ('USER_CREATE', 'Create system users.'),
    ('USER_READ', 'View system users.'),
    ('USER_UPDATE', 'Update user information.'),
    ('USER_DISABLE', 'Disable user accounts.'),
    ('USER_ENABLE', 'Enable user accounts.'),

    -- Roles
    ('ROLE_CREATE', 'Create roles.'),
    ('ROLE_READ', 'View roles.'),
    ('ROLE_UPDATE', 'Update roles.'),
    ('ROLE_DELETE', 'Delete roles.'),

    -- Role and User Assignments
    ('ROLE_PERMISSION_ASSIGN', 'Assign permissions to roles.'),
    ('ROLE_PERMISSION_REVOKE', 'Remove permissions from roles.'),
    ('USER_ROLE_ASSIGN', 'Assign roles to users.'),
    ('USER_ROLE_REVOKE', 'Remove roles from users.'),
    ('PERMISSION_READ', 'View available permissions.'),

    -- Audit and Reporting
    ('AUDIT_LOG_READ', 'View audit logs.'),
    ('REPORT_TRANSACTION_READ', 'View transaction reports.'),
    ('REPORT_ACCOUNT_READ', 'View account reports.'),
    ('REPORT_CUSTOMER_READ', 'View customer reports.'),
    ('REPORT_FRAUD_READ', 'View fraud reports.');