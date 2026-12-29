package com.doj0.bank_management_api.transaction.specification;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.transaction.entity.LedgerEntry;
import com.doj0.bank_management_api.transaction.entity.LedgerTransaction;
import com.doj0.bank_management_api.transaction.enums.LedgerEntryType;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;

public class EntrySpecification {

    public static Specification<LedgerEntry> belongsToCustomer(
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

    public static Specification<LedgerEntry> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) {
                return cb.conjunction();
            }

            if (query != null) {
                query.distinct(true);
            }

            String pattern = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";

            Join<LedgerEntry, LedgerTransaction> transaction =
                root.join("transaction", JoinType.INNER);

            Join<LedgerEntry, BankAccount> account =
                root.join("account", JoinType.INNER);

            Join<BankAccount, Customer> customer =
                account.join("customer", JoinType.INNER);

            return cb.or(
                cb.like(cb.lower(transaction.get("referenceNumber")), pattern),
                cb.like(cb.lower(transaction.get("description")), pattern),
                cb.like(cb.lower(account.get("accountNumber")), pattern),
                cb.like(cb.lower(customer.get("firstName")), pattern),
                cb.like(cb.lower(customer.get("lastName")), pattern),
                cb.like(cb.lower(customer.get("email")), pattern)
            );
        };
    }

    public static Specification<LedgerEntry> belongsToTransaction(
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

    public static Specification<LedgerEntry> belongsToAccount(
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

    public static Specification<LedgerEntry> hasType(
        LedgerEntryType type
    ) {
        return (root, query, cb) -> {
            if (type == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("type"), type);
        };
    }

    public static Specification<LedgerEntry> hasMinAmount(
        Integer minAmount
    ) {
        return (root, query, cb) -> {
            if (minAmount == null) {
                return cb.conjunction();
            }

            return cb.greaterThanOrEqualTo(
                root.<BigDecimal>get("amount"),
                BigDecimal.valueOf(minAmount)
            );
        };
    }

    public static Specification<LedgerEntry> hasMaxAmount(
        Integer maxAmount
    ) {
        return (root, query, cb) -> {
            if (maxAmount == null) {
                return cb.conjunction();
            }

            return cb.lessThanOrEqualTo(
                root.<BigDecimal>get("amount"),
                BigDecimal.valueOf(maxAmount)
            );
        };
    }
}
