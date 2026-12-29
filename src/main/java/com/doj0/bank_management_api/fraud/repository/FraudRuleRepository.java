package com.doj0.bank_management_api.fraud.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.fraud.entity.FraudRule;
import com.doj0.bank_management_api.fraud.enums.FraudRuleType;

public interface FraudRuleRepository 
    extends JpaRepository<FraudRule, UUID> {

    List<FraudRule> findByEnabledTrue();

    List<FraudRule> findByTypeAndEnabledTrue(FraudRuleType type);
}
