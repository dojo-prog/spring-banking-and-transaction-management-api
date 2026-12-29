package com.doj0.bank_management_api.account.service;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.mappers.BankAccountMapper;
import com.doj0.bank_management_api.account.repository.BankAccountRepository;
import com.doj0.bank_management_api.account.specification.BankAccountSpecification;
import com.doj0.bank_management_api.common.exception.custom.account.BankAccountNotFoundException;
import com.doj0.bank_management_api.common.util.RandomNumberGenerator;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.limit.service.TransactionLimitService;
import com.doj0.bank_management_api.security.auth.service.AuthService;
import com.doj0.bank_management_api.security.user.entity.User;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BankAccountService {

    private final long MAX_ACCOUNT = 3; 

    private final BankAccountRepository accountRepository;

    private final AuthService authService;
    private final TransactionLimitService limitService;

    private final BankAccountMapper accountMapper;

    public List<BankAccount> getCustomerAccounts(
        Authentication authentication
    ) {
        Customer currCustomer = authService
            .getCurrentUser(authentication)
            .getCustomer();

        return  accountRepository.findAll(
            BankAccountSpecification.belongsToCustomer(
                currCustomer.getId()
            )  
        );
    }

    public BankAccount getCustomerAccountByID(
        Authentication authentication,
        UUID id
    ) {
        User user = authService.getCurrentUser(authentication);

        Specification<BankAccount> spec = 
            BankAccountSpecification.belongsToCustomer(
                user.getCustomer().getId()
            )
            .and((root, query, cb) -> 
                cb.equal(root.get("id"), id)
            );

        return accountRepository.findOne(spec)
            .orElseThrow(() ->
                new BankAccountNotFoundException(id)
            );
    }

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
        BankAccount savedAccount = accountRepository.save(account);
    
        limitService.initializeLimits(savedAccount);

        return savedAccount;
    }


    private String generateAccountNumber() {
        return RandomNumberGenerator.generateUniqueNumber(
            12,
            accountRepository::existsByAccountNumber
        );
    }
}
