package com.doj0.bank_management_api.limit.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.limit.entity.TransactionLimit;

public interface TransactionLimitRepository 
    extends JpaRepository<TransactionLimit, UUID> {

    default List<TransactionLimit> saveAll(
        BankAccount account,
        Iterable<TransactionLimit> limits
    ) {
        List<TransactionLimit> toSave = new ArrayList<>();

        for (TransactionLimit limit : limits) {
            limit.setAccount(account);
            account.addTransactionLimit(limit);
            toSave.add(limit);
        }

        return saveAll(toSave);
    }
}
