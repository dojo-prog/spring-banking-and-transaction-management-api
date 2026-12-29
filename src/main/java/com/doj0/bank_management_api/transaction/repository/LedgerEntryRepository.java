package com.doj0.bank_management_api.transaction.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.doj0.bank_management_api.transaction.entity.LedgerEntry;
import com.doj0.bank_management_api.transaction.specification.EntrySpecification;

public interface LedgerEntryRepository 
    extends JpaRepository<LedgerEntry, UUID>,
    JpaSpecificationExecutor<LedgerEntry> {

    default Page<LedgerEntry> findCustomerEntries(
        UUID customerId, 
        Specification<LedgerEntry> specification,
        Pageable pageable
    ) {
        Specification<LedgerEntry> spec = 
            EntrySpecification.belongsToCustomer(customerId);

        if (specification != null) {
            spec = spec.and(specification);
        }

        return findAll(spec, pageable);
    }
}
