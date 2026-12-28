package com.doj0.bank_management_api.customer.service;

import java.math.BigDecimal;
import java.util.Locale;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.account.repository.BankAccountRepository;
import com.doj0.bank_management_api.common.exception.custom.customer.CustomerAddressNotFoundException;
import com.doj0.bank_management_api.common.exception.custom.user.UserEmailAlreadyExistsException;
import com.doj0.bank_management_api.common.exception.custom.user.UsernameAlreadyExistsException;
import com.doj0.bank_management_api.common.util.RandomNumberGenerator;
import com.doj0.bank_management_api.customer.dto.request.RegisterAddressRequest;
import com.doj0.bank_management_api.customer.dto.request.RegisterCustomerRequest;
import com.doj0.bank_management_api.customer.dto.request.UpdateCustomerAddressRequest;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.customer.entity.CustomerAddress;
import com.doj0.bank_management_api.customer.mappers.CustomerAddressMapper;
import com.doj0.bank_management_api.customer.mappers.CustomerMapper;
import com.doj0.bank_management_api.customer.repository.CustomerAddressRepository;
import com.doj0.bank_management_api.customer.repository.CustomerRepository;
import com.doj0.bank_management_api.security.user.dto.request.RegisterUserRequest;
import com.doj0.bank_management_api.security.user.mappers.UserMapper;
import com.doj0.bank_management_api.security.user.repository.UserRepository;
import com.doj0.bank_management_api.security.user_detail.model.CustomUserDetails;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerAddressRepository addressRepository;
    private final UserRepository userRepository;
    private final BankAccountRepository accountRepository;

    private final PasswordEncoder passwordEncoder;

    private final CustomerAddressMapper customerAddressMapper;
    private final CustomerMapper customerMapper;
    private final UserMapper userMapper;

    @Transactional
    public Customer register(
        RegisterCustomerRequest req
    ) {
        if (!req.getPassword().equals(req.getConfirmPassword())) {
            throw new IllegalArgumentException(
                "Passwords don't match"
            );
        }

        String username = req.getUsername().trim();

        String email = req.getEmail()
            .trim()
            .toLowerCase(Locale.ROOT);

        if (userRepository.existsByUsername(username)) {
            throw new UsernameAlreadyExistsException(
                "This username is already registered"
            );
        }

        if (customerRepository.existsByEmail(email)) {
            throw new UserEmailAlreadyExistsException(
                "This email is already registered"
            );
        }

        if (userRepository.existsByEmail(email)) {
            throw new UserEmailAlreadyExistsException(
                "This email is already registered"
            );
        }

        // Register Address
        RegisterAddressRequest addressReq = req.getAddress();
        CustomerAddress address = addressRepository.save(
            customerAddressMapper.toEntity(addressReq)
        );

        // Register Customer
        Customer customer = customerRepository.save(
            customerMapper.toEntity(req, address, generateCustomerNumber())
        );
        

        // Register User
        RegisterUserRequest userRequest = new RegisterUserRequest();
        userRequest.setUsername(username);
        userRequest.setEmail(email);

        userRepository.save(
            userMapper.toEntity(
                userRequest, 
                passwordEncoder.encode(req.getPassword()),
                customer
            )
        );

        // Register Account
        BankAccount account =  new BankAccount
        ();
        account.setAccountNumber(generateAccountNumber());
        account.setBalance(BigDecimal.ZERO);
        account.setCustomer(customer);

        accountRepository.save(account);

        return customer;
    }


    @Transactional 
    public CustomerAddress updateCustomerAddress(
        Authentication authentication,
        UpdateCustomerAddressRequest req
    ) {
        CustomUserDetails currUserDetails = 
            (CustomUserDetails) authentication.getPrincipal();

        CustomerAddress currCustomerAdd = currUserDetails
            .getUser()
            .getCustomer()
            .getAddress();

        if (currCustomerAdd == null) {
            throw new CustomerAddressNotFoundException(
                "Customer's corresponding address is missing"
            );
        }

        customerAddressMapper.updateEntity(req, currCustomerAdd);

        return currCustomerAdd;
    }

    
    // Helpers

    private String generateCustomerNumber() {
        return RandomNumberGenerator.generateUniqueNumber(
            12,
            customerRepository::existsByCustomerNumber
        );
    }

    private String generateAccountNumber() {
        return RandomNumberGenerator.generateUniqueNumber(
            12,
            accountRepository::existsByAccountNumber
        );
    }
}
