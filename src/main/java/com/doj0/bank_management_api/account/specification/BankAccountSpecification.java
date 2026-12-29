package com.doj0.bank_management_api.account.specification;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.enums.BankAccountStatus;
import com.doj0.bank_management_api.customer.entity.Customer;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;

public class BankAccountSpecification {

    public static Specification<BankAccount> belongsToCustomer(
        UUID customerId
    ) {
        return (root, query, cb) -> {
            if (customerId == null) {
                return cb.conjunction();
            }

            return cb.equal(
                root.get("customer").get("id"),
                customerId
            );
        };
    }

    public static Specification<BankAccount> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) {
                return cb.conjunction();
            }

            String pattern = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";

            Join<BankAccount, Customer> customer =
                root.join("customer", JoinType.INNER);

            return cb.or(
                cb.like(cb.lower(root.get("accountNumber")), pattern),
                cb.like(cb.lower(customer.get("firstName")), pattern),
                cb.like(cb.lower(customer.get("lastName")), pattern),
                cb.like(cb.lower(customer.get("email")), pattern)
            );
        };
    }

    public static Specification<BankAccount> hasStatus(
        BankAccountStatus status
    ) {
        return (root, query, cb) -> {
            if (status == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("status"), status);
        };
    }

    public static Specification<BankAccount> hasMinBalance(
        Integer minBalance
    ) {
        return (root, query, cb) -> {
            if (minBalance == null) {
                return cb.conjunction();
            }

            return cb.greaterThanOrEqualTo(
                root.<BigDecimal>get("balance"),
                BigDecimal.valueOf(minBalance)
            );
        };
    }

    public static Specification<BankAccount> hasMaxBalance(
        Integer maxBalance
    ) {
        return (root, query, cb) -> {
            if (maxBalance == null) {
                return cb.conjunction();
            }

            return cb.lessThanOrEqualTo(
                root.<BigDecimal>get("balance"),
                BigDecimal.valueOf(maxBalance)
            );
        };
    }
}
