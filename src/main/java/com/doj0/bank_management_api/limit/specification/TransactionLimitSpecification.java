package com.doj0.bank_management_api.limit.specification;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.limit.entity.TransactionLimit;
import com.doj0.bank_management_api.limit.enums.TransactionLimitPeriod;
import com.doj0.bank_management_api.limit.enums.TransactionLimitType;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;

public class TransactionLimitSpecification {

    public static Specification<TransactionLimit> belongsToAccount(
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

    public static Specification<TransactionLimit> belongsToCustomer(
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

    public static Specification<TransactionLimit> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) {
                return cb.conjunction();
            }

            String pattern = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";

            Join<TransactionLimit, BankAccount> account =
                root.join("account", JoinType.INNER);

            Join<BankAccount, Customer> customer =
                account.join("customer", JoinType.INNER);

            return cb.or(
                cb.like(cb.lower(account.get("accountNumber")), pattern),
                cb.like(cb.lower(customer.get("firstName")), pattern),
                cb.like(cb.lower(customer.get("lastName")), pattern),
                cb.like(cb.lower(customer.get("email")), pattern)
            );
        };
    }

    public static Specification<TransactionLimit> hasType(
        TransactionLimitType type
    ) {
        return (root, query, cb) -> {
            if (type == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("type"), type);
        };
    }

    public static Specification<TransactionLimit> hasPeriod(
        TransactionLimitPeriod period
    ) {
        return (root, query, cb) -> {
            if (period == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("period"), period);
        };
    }

    public static Specification<TransactionLimit> isEnabled(
        Boolean enabled
    ) {
        return (root, query, cb) -> {
            if (enabled == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("enabled"), enabled);
        };
    }

    public static Specification<TransactionLimit> hasMinAmount(
        Integer minAmount
    ) {
        return (root, query, cb) -> {
            if (minAmount == null) {
                return cb.conjunction();
            }

            return cb.greaterThanOrEqualTo(
                root.<BigDecimal>get("limitAmount"),
                BigDecimal.valueOf(minAmount)
            );
        };
    }

    public static Specification<TransactionLimit> hasMaxAmount(
        Integer maxAmount
    ) {
        return (root, query, cb) -> {
            if (maxAmount == null) {
                return cb.conjunction();
            }

            return cb.lessThanOrEqualTo(
                root.<BigDecimal>get("limitAmount"),
                BigDecimal.valueOf(maxAmount)
            );
        };
    }
}
