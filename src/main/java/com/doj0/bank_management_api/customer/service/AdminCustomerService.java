package com.doj0.bank_management_api.customer.service;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.enums.BankAccountStatus;
import com.doj0.bank_management_api.common.exception.custom.customer.CustomerNotFoundException;
import com.doj0.bank_management_api.customer.dto.request.CustomerSearchRequest;
import com.doj0.bank_management_api.customer.dto.request.UpdateCustomerStatusRequest;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.customer.enums.CustomerStatus;
import com.doj0.bank_management_api.customer.repository.CustomerRepository;
import com.doj0.bank_management_api.customer.specification.CustomerSpecification;
import com.doj0.bank_management_api.customer.validation.CustomerValidator;

import jakarta.persistence.criteria.JoinType;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminCustomerService {

    private final CustomerRepository customerRepository;

    public Page<Customer> getCustomers(
        CustomerSearchRequest req
    ) {

        Specification<Customer> spec =
            (root, query, cb) -> {
                var user = root.join("user", JoinType.INNER);
                var userRoles = user.join("userRoles", JoinType.INNER);
                var role = userRoles.join("role", JoinType.INNER);

                return cb.equal(role.get("name"), "CUSTOMER");
            };

        if (req.getKeyword() != null) {
            spec = spec.and(
                CustomerSpecification.hasKeyword(req.getKeyword())
            );
        }     
        
        if (req.getStatus() != null) {
            spec = spec.and(
                CustomerSpecification.hasStatus(req.getStatus())
            );
        }

        Pageable pageable = PageRequest.of(
            req.getPage(), 
            req.getSize(),
            Sort.by(
                req.getDirection(),
                req.getSortBy().getField()
            )
        );

        return customerRepository.findAll(spec, pageable);
    }

    public Customer getCustomerById(
        UUID id
    ) {
        return customerRepository.findById(id)
            .orElseThrow(() -> 
                new CustomerNotFoundException(id)
            );
    }

    @Transactional
    public Customer updateCustomerStatus(
        UUID id, 
        UpdateCustomerStatusRequest req
    ) {
        Customer customer = customerRepository.findById(id)
            .orElseThrow(() -> 
                new CustomerNotFoundException(id)
            );

        List<BankAccount> accounts = customer.getBankAccounts();

        CustomerValidator.validateStatusTransition(
            customer.getStatus(), 
            req.getNewStatus()
        );

        BankAccountStatus newAccountStatus = switch(req.getNewStatus()) {
            case CustomerStatus.ACTIVE -> BankAccountStatus.ACTIVE;
            case CustomerStatus.SUSPENDED -> BankAccountStatus.FROZEN;
            case CustomerStatus.CLOSED -> BankAccountStatus.CLOSED;

            default -> null; 
        };

        if (newAccountStatus != null && 
            accounts.size() > 0
        ) {
            for (BankAccount account : accounts) {
                account.setStatus(newAccountStatus);
            }
        }

        customer.setStatus(req.getNewStatus());

        return customer;
    }
}
