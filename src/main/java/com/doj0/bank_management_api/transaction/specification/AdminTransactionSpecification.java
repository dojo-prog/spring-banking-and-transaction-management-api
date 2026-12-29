package com.doj0.bank_management_api.transaction.specification;

import java.util.Locale;

import org.springframework.data.jpa.domain.Specification;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.transaction.entity.LedgerEntry;
import com.doj0.bank_management_api.transaction.entity.LedgerTransaction;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;

public class AdminTransactionSpecification
    extends TransactionSpecification {

    public static Specification<LedgerTransaction> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) {
                return cb.conjunction();
            }

            String pattern = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";

            Join<LedgerTransaction, LedgerEntry> entry =
                root.join("entries", JoinType.INNER);

            Join<LedgerEntry, BankAccount> account =
                entry.join("account", JoinType.INNER);

            Join<BankAccount, Customer> customer =
                account.join("customer", JoinType.INNER);

            return cb.or(
                cb.like(cb.lower(root.get("referenceNumber")), pattern),
                cb.like(cb.lower(account.get("accountNumber")), pattern),
                cb.like(cb.lower(customer.get("firstName")), pattern),
                cb.like(cb.lower(customer.get("lastName")), pattern),
                cb.like(cb.lower(customer.get("email")), pattern)
            );
        };
    }
}
