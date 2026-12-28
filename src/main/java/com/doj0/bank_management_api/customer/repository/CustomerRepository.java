package com.doj0.bank_management_api.customer.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.doj0.bank_management_api.customer.entity.Customer;

public interface CustomerRepository 
    extends JpaRepository<Customer, UUID>,
    JpaSpecificationExecutor<Customer> {

    Optional<Customer> findByUsername(String username);

    Optional<Customer> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByCustomerNumber(String customerNumber);
}
