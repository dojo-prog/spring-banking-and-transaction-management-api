package com.doj0.bank_management_api.customer.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.customer.entity.Customer;

public interface CustomerRepository 
    extends JpaRepository<Customer, UUID> {
}
