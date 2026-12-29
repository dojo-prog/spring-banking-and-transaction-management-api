package com.doj0.bank_management_api.transfer.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.doj0.bank_management_api.transfer.entity.FundTransfer;
import com.doj0.bank_management_api.transfer.specification.FundTransferSpecification;

public interface FundTransferRepository 
    extends JpaRepository<FundTransfer, UUID>,
    JpaSpecificationExecutor<FundTransfer> {

    default Page<FundTransfer> findCustomerFundTransfers(
        UUID customerId,
        Specification<FundTransfer> specification,
        Pageable pageable
    ) {
        Specification<FundTransfer> spec =
            FundTransferSpecification.belongsToCustomer(customerId);

        if (specification != null) {
            spec = spec.and(specification);
        }

        return findAll(spec, pageable);
    }
}
