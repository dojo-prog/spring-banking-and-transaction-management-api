package com.doj0.bank_management_api.account.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.account.entity.BankAccount;

public interface BankAccountRepository 
    extends JpaRepository<BankAccount, UUID> {
}
