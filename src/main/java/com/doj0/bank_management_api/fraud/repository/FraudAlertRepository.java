package com.doj0.bank_management_api.fraud.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.fraud.entity.FraudAlert;

public interface FraudAlertRepository 
    extends JpaRepository<FraudAlert, UUID> {
}
