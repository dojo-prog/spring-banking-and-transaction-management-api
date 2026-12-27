package com.doj0.bank_management_api.transaction.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.transaction.entity.LedgerEntry;

public interface LedgerEntryRepository 
    extends JpaRepository<LedgerEntry, UUID> {
}
