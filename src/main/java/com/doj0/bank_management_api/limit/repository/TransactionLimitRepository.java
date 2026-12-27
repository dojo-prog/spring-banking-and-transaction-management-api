package com.doj0.bank_management_api.limit.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.limit.entity.TransactionLimit;

public interface TransactionLimitRepository 
    extends JpaRepository<TransactionLimit, UUID> {
}
