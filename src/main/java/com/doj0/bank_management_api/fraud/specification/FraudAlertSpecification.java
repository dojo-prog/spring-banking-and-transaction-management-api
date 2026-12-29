package com.doj0.bank_management_api.fraud.specification;

import java.util.Locale;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.fraud.entity.FraudAlert;
import com.doj0.bank_management_api.fraud.entity.FraudRule;
import com.doj0.bank_management_api.fraud.enums.FraudAlertStatus;
import com.doj0.bank_management_api.fraud.enums.FraudRiskLevel;
import com.doj0.bank_management_api.fraud.enums.FraudRuleType;
import com.doj0.bank_management_api.transaction.entity.LedgerTransaction;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;

public class FraudAlertSpecification {

    public static Specification<FraudAlert> belongsToAccount(
        UUID accountId
    ) {
        return (root, query, cb) -> {
            if (accountId == null) {
                return cb.conjunction();
            }

            return cb.equal(
                root.get("account").get("id"),
                accountId
            );
        };
    }

    public static Specification<FraudAlert> belongsToCustomer(
        UUID customerId
    ) {
        return (root, query, cb) -> {
            if (customerId == null) {
                return cb.conjunction();
            }

            return cb.equal(
                root.get("account").get("customer").get("id"),
                customerId
            );
        };
    }

    public static Specification<FraudAlert> belongsToTransaction(
        UUID transactionId
    ) {
        return (root, query, cb) -> {
            if (transactionId == null) {
                return cb.conjunction();
            }

            return cb.equal(
                root.get("transaction").get("id"),
                transactionId
            );
        };
    }

    public static Specification<FraudAlert> belongsToRule(
        UUID fraudRuleId
    ) {
        return (root, query, cb) -> {
            if (fraudRuleId == null) {
                return cb.conjunction();
            }

            return cb.equal(
                root.get("fraudRule").get("id"),
                fraudRuleId
            );
        };
    }

    public static Specification<FraudAlert> hasRuleType(
        FraudRuleType ruleType
    ) {
        return (root, query, cb) -> {
            if (ruleType == null) {
                return cb.conjunction();
            }

            Join<FraudAlert, FraudRule> rule =
                root.join("fraudRule", JoinType.INNER);

            return cb.equal(rule.get("type"), ruleType);
        };
    }

    public static Specification<FraudAlert> hasRiskLevel(
        FraudRiskLevel riskLevel
    ) {
        return (root, query, cb) -> {
            if (riskLevel == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("riskLevel"), riskLevel);
        };
    }

    public static Specification<FraudAlert> hasStatus(
        FraudAlertStatus status
    ) {
        return (root, query, cb) -> {
            if (status == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("status"), status);
        };
    }

    public static Specification<FraudAlert> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) {
                return cb.conjunction();
            }

            String pattern = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";

            Join<FraudAlert, BankAccount> account =
                root.join("account", JoinType.INNER);

            Join<BankAccount, Customer> customer =
                account.join("customer", JoinType.INNER);

            Join<FraudAlert, LedgerTransaction> transaction =
                root.join("transaction", JoinType.INNER);

            Join<FraudAlert, FraudRule> rule =
                root.join("fraudRule", JoinType.INNER);

            return cb.or(
                cb.like(cb.lower(root.get("description")), pattern),
                cb.like(cb.lower(account.get("accountNumber")), pattern),
                cb.like(cb.lower(customer.get("firstName")), pattern),
                cb.like(cb.lower(customer.get("lastName")), pattern),
                cb.like(cb.lower(customer.get("email")), pattern),
                cb.like(cb.lower(transaction.get("referenceNumber")), pattern),
                cb.like(cb.lower(rule.get("name")), pattern)
            );
        };
    }
}
