package com.doj0.bank_management_api.transfer.specification;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.transfer.entity.FundTransfer;
import com.doj0.bank_management_api.transfer.enums.FundTransferStatus;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;

public class FundTransferSpecification {

    public static Specification<FundTransfer> belongsToCustomer(
        UUID customerId
    ) {
        return (root, query, cb) -> {
            if (customerId == null) {
                return cb.conjunction();
            }

            if (query != null) {
                query.distinct(true);
            }

            Join<FundTransfer, BankAccount> senderAccount =
                root.join("senderAccount", JoinType.INNER);

            Join<FundTransfer, BankAccount> recipientAccount =
                root.join("recipientAccount", JoinType.INNER);

            return cb.or(
                cb.equal(
                    senderAccount.get("customer").get("id"),
                    customerId
                ),
                cb.equal(
                    recipientAccount.get("customer").get("id"),
                    customerId
                )
            );
        };
    }

    public static Specification<FundTransfer> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) {
                return cb.conjunction();
            }

            if (query != null) {
                query.distinct(true);
            }

            String pattern = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";

            Join<FundTransfer, BankAccount> senderAccount =
                root.join("senderAccount", JoinType.INNER);

            Join<BankAccount, Customer> senderCustomer =
                senderAccount.join("customer", JoinType.INNER);

            Join<FundTransfer, BankAccount> recipientAccount =
                root.join("recipientAccount", JoinType.INNER);

            Join<BankAccount, Customer> recipientCustomer =
                recipientAccount.join("customer", JoinType.INNER);

            return cb.or(
                cb.like(cb.lower(root.get("referenceNumber")), pattern),
                cb.like(cb.lower(root.get("description")), pattern),
                cb.like(cb.lower(senderAccount.get("accountNumber")), pattern),
                cb.like(cb.lower(senderCustomer.get("firstName")), pattern),
                cb.like(cb.lower(senderCustomer.get("lastName")), pattern),
                cb.like(cb.lower(senderCustomer.get("email")), pattern),
                cb.like(cb.lower(recipientAccount.get("accountNumber")), pattern),
                cb.like(cb.lower(recipientCustomer.get("firstName")), pattern),
                cb.like(cb.lower(recipientCustomer.get("lastName")), pattern),
                cb.like(cb.lower(recipientCustomer.get("email")), pattern)
            );
        };
    }

    public static Specification<FundTransfer> belongsToLedgerTransaction(
        UUID ledgerTransactionId
    ) {
        return (root, query, cb) -> {
            if (ledgerTransactionId == null) {
                return cb.conjunction();
            }

            return cb.equal(
                root.get("ledgerTransaction").get("id"),
                ledgerTransactionId
            );
        };
    }

    public static Specification<FundTransfer> belongsToSenderAccount(
        UUID senderAccountId
    ) {
        return (root, query, cb) -> {
            if (senderAccountId == null) {
                return cb.conjunction();
            }

            return cb.equal(
                root.get("senderAccount").get("id"),
                senderAccountId
            );
        };
    }

    public static Specification<FundTransfer> belongsToRecipientAccount(
        UUID recipientAccountId
    ) {
        return (root, query, cb) -> {
            if (recipientAccountId == null) {
                return cb.conjunction();
            }

            return cb.equal(
                root.get("recipientAccount").get("id"),
                recipientAccountId
            );
        };
    }

    public static Specification<FundTransfer> hasStatus(
        FundTransferStatus status
    ) {
        return (root, query, cb) -> {
            if (status == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("status"), status);
        };
    }

    public static Specification<FundTransfer> hasMinAmount(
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

    public static Specification<FundTransfer> hasMaxAmount(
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
