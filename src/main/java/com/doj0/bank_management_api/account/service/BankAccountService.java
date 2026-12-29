package com.doj0.bank_management_api.account.service;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.mappers.BankAccountMapper;
import com.doj0.bank_management_api.account.repository.BankAccountRepository;
import com.doj0.bank_management_api.common.util.RandomNumberGenerator;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.security.auth.service.AuthService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BankAccountService {

    private final long MAX_ACCOUNT = 3; 

    private final BankAccountRepository accountRepository;

    private final AuthService authService;

    private final BankAccountMapper accountMapper;

    @Transactional
    public BankAccount createAccount(
        Authentication authentication
    ) {
        Customer currCustomer = authService
            .getCurrentUser(authentication)
            .getCustomer();

        if (accountRepository.countByCustomerId(currCustomer.getId()) >= 3) {
            throw new IllegalArgumentException(
                "Max number of account reached (" + MAX_ACCOUNT + ")" 
            );
        } 

        BankAccount account = accountMapper.toEntity(
            generateAccountNumber(), 
            currCustomer 
        );
        return accountRepository.save(account);
    }


    private String generateAccountNumber() {
        return RandomNumberGenerator.generateUniqueNumber(
            12,
            accountRepository::existsByAccountNumber
        );
    }
}
