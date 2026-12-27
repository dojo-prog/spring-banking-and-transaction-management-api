package com.doj0.bank_management_api.transfer.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.transfer.entity.FundTransfer;

public interface FundTransferRepository 
    extends JpaRepository<FundTransfer, UUID> {
}
