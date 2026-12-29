package com.doj0.bank_management_api.limit.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.limit.entity.TransactionLimit;
import com.doj0.bank_management_api.limit.enums.TransactionLimitPeriod;
import com.doj0.bank_management_api.limit.enums.TransactionLimitType;

public interface TransactionLimitRepository 
    extends JpaRepository<TransactionLimit, UUID>,
    JpaSpecificationExecutor<TransactionLimit> {

    Optional<TransactionLimit> findByAccountIdAndTypeAndPeriod(
        UUID accountId,
        TransactionLimitType type,
        TransactionLimitPeriod period
    );

    List<TransactionLimit> findByAccountIdAndType(
        UUID accountId,
        TransactionLimitType type
    );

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
