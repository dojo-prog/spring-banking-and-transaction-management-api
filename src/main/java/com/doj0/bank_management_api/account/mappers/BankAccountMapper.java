package com.doj0.bank_management_api.account.mappers;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.account.dto.reference.BankAccountReference;
import com.doj0.bank_management_api.account.dto.request.UpdateAccountStatusRequest;
import com.doj0.bank_management_api.account.dto.response.BankAccountResponse;
import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.enums.BankAccountStatus;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.customer.mappers.CustomerMapper;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class BankAccountMapper {

    private final CustomerMapper customerMapper;

    public BankAccount toEntity(
        String accountNumber,
        Customer customer
    ) {

        BankAccount account = new BankAccount();

        account.setAccountNumber(accountNumber);
        account.setCustomer(customer);
        account.setBalance(BigDecimal.ZERO);
        account.setStatus(BankAccountStatus.PENDING);

        return account;
    }

    public void updateEntityStatus(
        UpdateAccountStatusRequest request,
        BankAccount entity
    ) {
        entity.setStatus(request.getNewStatus());
    }

    public BankAccountResponse toResponse(BankAccount entity) {
        if (entity == null) {
            return null;
        }

        return new BankAccountResponse(
            entity.getId(),
            entity.getAccountNumber(),
            customerMapper.toReference(entity.getCustomer()),
            entity.getBalance(),
            entity.getStatus(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }

    public BankAccountReference toReference(BankAccount entity) {
        if (entity == null) {
            return null;
        }

        return new BankAccountReference(
            entity.getId(),
            entity.getAccountNumber()
        );
    }
}
