package com.doj0.bank_management_api.transaction.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.doj0.bank_management_api.transaction.entity.LedgerTransaction;
import com.doj0.bank_management_api.transaction.specification.TransactionSpecification;

public interface LedgerTransactionRepository 
    extends JpaRepository<LedgerTransaction, UUID>,
    JpaSpecificationExecutor<LedgerTransaction> {

    default Page<LedgerTransaction> findCustomerTransactions(
        UUID customerId,
        Specification<LedgerTransaction> specification,
        Pageable pageable
    ) {
        Specification<LedgerTransaction> spec =
            TransactionSpecification.belongsToCustomer(customerId);

        if (specification != null) {
            spec = spec.and(specification);
        }

        return findAll(spec, pageable);
    }
}
