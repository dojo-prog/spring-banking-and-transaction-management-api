package com.doj0.bank_management_api.transaction.specification;

import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

import com.doj0.bank_management_api.transaction.entity.LedgerEntry;
import com.doj0.bank_management_api.transaction.entity.LedgerTransaction;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionStatus;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionType;

import jakarta.persistence.criteria.Join;

public class TransactionSpecification {

    public static Specification<LedgerTransaction> belongsToCustomer(UUID customerId) {
        return (root, query, cb) -> {
            if (customerId == null) {
                return cb.conjunction();
            }

            if (query != null) {
                query.distinct(true);
            }

            Join<LedgerTransaction, LedgerEntry> entries = root.join("entries");

            return cb.equal(
                entries.get("account").get("customer").get("id"),
                customerId
            );
        };
    }

    public static Specification<LedgerTransaction> hasType(
        LedgerTransactionType type
    ) {
        return (root, query, cb) -> {
            if (type == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("type"), type);
        };
    }

    public static Specification<LedgerTransaction> hasStatus(
        LedgerTransactionStatus status
    ) {
        return (root, query, cb) -> {
            if (status == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("status"), status);
        };
    }
}
