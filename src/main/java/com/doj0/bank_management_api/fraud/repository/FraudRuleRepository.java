package com.doj0.bank_management_api.fraud.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.fraud.entity.FraudRule;

public interface FraudRuleRepository 
    extends JpaRepository<FraudRule, UUID> {
}
