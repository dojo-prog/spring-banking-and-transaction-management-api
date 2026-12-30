package com.doj0.bank_management_api.common.exception.db;

import com.doj0.bank_management_api.common.exception.custom.*;
import com.doj0.bank_management_api.common.exception.custom.account.*;
import com.doj0.bank_management_api.common.exception.custom.customer.*;
import com.doj0.bank_management_api.common.exception.custom.fraud.*;
import com.doj0.bank_management_api.common.exception.custom.idempotency.*;
import com.doj0.bank_management_api.common.exception.custom.limit.*;
import com.doj0.bank_management_api.common.exception.custom.role.*;
import com.doj0.bank_management_api.common.exception.custom.transaction.*;
import com.doj0.bank_management_api.common.exception.custom.transfer.*;
import com.doj0.bank_management_api.common.exception.custom.user.*;
import org.postgresql.util.PSQLException;
import org.postgresql.util.ServerErrorMessage;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

@Component
public class DatabaseExceptionTranslator {

    public RuntimeException translate(
        DataIntegrityViolationException ex
    ) {

        Throwable cause = ex.getMostSpecificCause();

        if (cause instanceof PSQLException psqlException) {

            ServerErrorMessage serverError = psqlException.getServerErrorMessage();

            if (serverError == null) {
                return new RuntimeException("A database constraint was violated", ex);
            }

            if ("23502".equals(serverError.getSQLState())) {
                String column = serverError.getColumn();
                return new RequiredFieldMissingException(
                    column != null && !column.isBlank() ? column : "unknown"
                );
            }

            String constraint = serverError.getConstraint();

            if (constraint == null) {
                return new RuntimeException("A database constraint was violated", ex);
            }

            String detail = serverError.getDetail();
            String[] values = extractValues(detail);
            String fallback = detail != null && !detail.isBlank() ? detail : constraint;
            boolean stillReferenced = detail != null && detail.contains("is still referenced");

            return switch (constraint) {

                case "uk_customer_number" ->
                    new CustomerNumberAlreadyExistsException(value(values, 0));
                case "uk_customer_email" ->
                    new CustomerEmailAlreadyExistsException(value(values, 0));
                case "uk_customer_phone_number" ->
                    new CustomerPhoneNumberAlreadyExistsException(value(values, 0));
                case "chk_customer_status" ->
                    new InvalidCustomerStatusException(fallback);

                case "uk_user_username" ->
                    new UsernameAlreadyExistsException(value(values, 0));
                case "uk_user_email" ->
                    new UserEmailAlreadyExistsException(value(values, 0));
                case "chk_user_status" ->
                    new InvalidUserStatusException(fallback);

                case "uk_bank_account_number" ->
                    new BankAccountNumberAlreadyExistsException(value(values, 0));
                case "chk_bank_account_status" ->
                    new InvalidBankAccountStatusException(fallback);

                case "uk_ledger_transaction_reference_number" ->
                    new TransactionReferenceAlreadyExistsException(value(values, 0));
                case "chk_ledger_transaction_type" ->
                    new InvalidTransactionTypeException(fallback);
                case "chk_ledger_transaction_status" ->
                    new InvalidTransactionStatusException(fallback);

                case "chk_ledger_entry_type" ->
                    new InvalidLedgerEntryTypeException(fallback);
                case "chk_ledger_entry_amount" ->
                    new InvalidAmountException("Invalid ledger entry amount: " + fallback);

                case "uk_fund_transfer_reference_number" ->
                    new TransferReferenceAlreadyExistsException(value(values, 0));
                case "uk_fund_transfer_sender_recipient_transaction" ->
                    new DuplicateFundTransferException(
                        value(values, 0),
                        value(values, 1),
                        value(values, 2)
                    );
                case "chk_fund_transfer_sender_recipient" ->
                    new SelfTransferNotAllowedException(fallback);
                case "chk_fund_transfer_amount" ->
                    new InvalidAmountException("Invalid fund transfer amount: " + fallback);
                case "chk_fund_transfer_status" ->
                    new InvalidTransferStatusException(fallback);

                case "uk_transaction_limit_account_type_period" ->
                    new TransactionLimitAlreadyExistsException(
                        value(values, 0),
                        value(values, 1),
                        value(values, 2)
                    );
                case "chk_transaction_limit_type" ->
                    new InvalidTransactionLimitTypeException(fallback);
                case "chk_transaction_limit_amount" ->
                    new InvalidAmountException("Invalid transaction limit amount: " + fallback);
                case "chk_transaction_limit_period" ->
                    new InvalidTransactionLimitPeriodException(fallback);

                case "uq_transaction_limit_usage_limit_period" ->
                    new TransactionLimitUsageAlreadyExistsException(
                        value(values, 0),
                        value(values, 1)
                    );
                case "chk_transaction_limit_usage_amount_used" ->
                    new InvalidAmountException("Invalid transaction limit usage amount: " + fallback);

                case "uk_fraud_rule_type" ->
                    new DuplicateFraudRuleTypeException(value(values, 0));
                case "chk_fraud_rule_threshold" ->
                    new InvalidFraudRuleThresholdException("Invalid fraud rule threshold: " + fallback);
                case "chk_fraud_rule_type" ->
                    new InvalidFraudRuleTypeException(fallback);

                case "uk_fraud_alert" ->
                    new FraudAlertAlreadyExistsException(
                        value(values, 0),
                        value(values, 1),
                        value(values, 2)
                    );
                case "chk_fraud_alert_risk_level" ->
                    new InvalidFraudRiskLevelException(fallback);
                case "chk_fraud_alert_status" ->
                    new InvalidFraudAlertStatusException(fallback);

                case "uk_idempotency_user_operation_key" ->
                    new IdempotencyKeyConflictException();

                case "uk_role_name" ->
                    new RoleAlreadyExistsException(value(values, 0));
                case "uk_permission_name" ->
                    new PermissionAlreadyExistsException(value(values, 0));

                case "user_role_pkey" ->
                    new UserRoleAlreadyAssignedException(
                        value(values, 0),
                        value(values, 1)
                    );
                case "role_permission_pkey" ->
                    new RolePermissionAlreadyAssignedException(
                        value(values, 0),
                        value(values, 1)
                    );

                case "customer_addresses_pkey" ->
                    new DuplicateResourceException("Customer address", value(values, 0));
                case "customers_pkey" ->
                    new DuplicateResourceException("Customer", value(values, 0));
                case "users_pkey" ->
                    new DuplicateResourceException("User", value(values, 0));
                case "bank_accounts_pkey" ->
                    new DuplicateResourceException("Bank account", value(values, 0));
                case "ledger_transactions_pkey" ->
                    new DuplicateResourceException("Ledger transaction", value(values, 0));
                case "ledger_entries_pkey" ->
                    new DuplicateResourceException("Ledger entry", value(values, 0));
                case "fund_transfers_pkey" ->
                    new DuplicateResourceException("Fund transfer", value(values, 0));
                case "transaction_limits_pkey" ->
                    new DuplicateResourceException("Transaction limit", value(values, 0));
                case "transaction_limit_usages_pkey" ->
                    new DuplicateResourceException("Transaction limit usage", value(values, 0));
                case "fraud_rules_pkey" ->
                    new DuplicateResourceException("Fraud rule", value(values, 0));
                case "fraud_alerts_pkey" ->
                    new DuplicateResourceException("Fraud alert", value(values, 0));
                case "roles_pkey" ->
                    new DuplicateResourceException("Role", value(values, 0));
                case "permissions_pkey" ->
                    new DuplicateResourceException("Permission", value(values, 0));

                case "customers_address_id_fkey" ->
                    stillReferenced
                        ? new CustomerAddressInUseException(value(values, 0))
                        : new CustomerAddressNotFoundException(value(values, 0));
                case "users_customer_id_fkey" ->
                    new CustomerNotFoundException(value(values, 0));
                case "bank_accounts_customer_id_fkey" ->
                    stillReferenced
                        ? new CustomerInUseException(value(values, 0))
                        : new CustomerNotFoundException(value(values, 0));
                case "ledger_entries_transaction_id_fkey" ->
                    stillReferenced
                        ? new LedgerTransactionInUseException(value(values, 0))
                        : new LedgerTransactionNotFoundException(value(values, 0));
                case "ledger_entries_account_id_fkey" ->
                    stillReferenced
                        ? new BankAccountInUseException(value(values, 0))
                        : new BankAccountNotFoundException(value(values, 0));
                case "fund_transfers_sender_account_id_fkey",
                     "fund_transfers_recipient_account_id_fkey" ->
                    stillReferenced
                        ? new BankAccountInUseException(value(values, 0))
                        : new BankAccountNotFoundException(value(values, 0));
                case "fund_transfers_ledger_transaction_id_fkey" ->
                    stillReferenced
                        ? new LedgerTransactionInUseException(value(values, 0))
                        : new LedgerTransactionNotFoundException(value(values, 0));
                case "transaction_limits_account_id_fkey" ->
                    stillReferenced
                        ? new BankAccountInUseException(value(values, 0))
                        : new BankAccountNotFoundException(value(values, 0));
                case "transaction_limit_usages_limit_id_fkey" ->
                    stillReferenced
                        ? new TransactionLimitInUseException(value(values, 0))
                        : new TransactionLimitNotFoundException(value(values, 0));
                case "fraud_alerts_account_id_fkey" ->
                    stillReferenced
                        ? new BankAccountInUseException(value(values, 0))
                        : new BankAccountNotFoundException(value(values, 0));
                case "fraud_alerts_transaction_id_fkey" ->
                    stillReferenced
                        ? new LedgerTransactionInUseException(value(values, 0))
                        : new LedgerTransactionNotFoundException(value(values, 0));
                case "fraud_alerts_fraud_rule_id_fkey" ->
                    stillReferenced
                        ? new FraudRuleInUseException(value(values, 0))
                        : new FraudRuleNotFoundException(value(values, 0));
                case "user_role_user_id_fkey" ->
                    stillReferenced
                        ? new UserInUseException(value(values, 0))
                        : new UserNotFoundException(value(values, 0));
                case "user_role_role_id_fkey" ->
                    stillReferenced
                        ? new RoleInUseException(value(values, 0))
                        : new RoleNotFoundException(value(values, 0));
                case "role_permission_role_id_fkey" ->
                    stillReferenced
                        ? new RoleInUseException(value(values, 0))
                        : new RoleNotFoundException(value(values, 0));
                case "role_permission_permission_id_fkey" ->
                    stillReferenced
                        ? new PermissionInUseException(value(values, 0))
                        : new PermissionNotFoundException(value(values, 0));

                default ->
                    new RuntimeException(
                        "A database constraint was violated: " + constraint,
                        ex
                    );
            };
        }

        return new RuntimeException(
            "A database constraint was violated",
            ex
        );
    }

    private String value(String[] values, int index) {
        return index < values.length ? values[index] : "unknown";
    }

    private String[] extractValues(String detail) {

        if (detail == null) {
            return new String[0];
        }

        int start = detail.indexOf("=(");

        if (start < 0) {
            return new String[0];
        }

        int valueStart = start + 2;
        int valueEnd = detail.indexOf(')', valueStart);

        if (valueEnd < 0) {
            return new String[0];
        }

        return detail.substring(valueStart, valueEnd).split(",\\s*");
    }

}
