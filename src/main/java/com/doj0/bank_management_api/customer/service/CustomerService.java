package com.doj0.bank_management_api.customer.service;

import java.util.Locale;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.common.exception.custom.customer.CustomerAddressNotFoundException;
import com.doj0.bank_management_api.common.exception.custom.role.RoleNotFoundException;
import com.doj0.bank_management_api.common.exception.custom.role.UserRoleAlreadyAssignedException;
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
import com.doj0.bank_management_api.security.role.entity.Role;
import com.doj0.bank_management_api.security.role.repository.RoleRepository;
import com.doj0.bank_management_api.security.user.dto.request.RegisterUserRequest;
import com.doj0.bank_management_api.security.user.entity.User;
import com.doj0.bank_management_api.security.user.entity.UserRoleId;
import com.doj0.bank_management_api.security.user.mappers.UserMapper;
import com.doj0.bank_management_api.security.user.mappers.UserRoleMapper;
import com.doj0.bank_management_api.security.user.repository.UserRepository;
import com.doj0.bank_management_api.security.user.repository.UserRoleRepository;
import com.doj0.bank_management_api.security.user_detail.model.CustomUserDetails;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerAddressRepository addressRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;

    private final PasswordEncoder passwordEncoder;

    private final CustomerAddressMapper customerAddressMapper;
    private final CustomerMapper customerMapper;
    private final UserMapper userMapper;
    private final UserRoleMapper userRoleMapper;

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

        User savedUser = userRepository.save(
            userMapper.toEntity(
                userRequest, 
                passwordEncoder.encode(req.getPassword()),
                customer
            )
        );

        addCustomerRole(savedUser);
            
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
            throw new CustomerAddressNotFoundException(null);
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

    private void addCustomerRole(User user) {
        Role customerRole = roleRepository.findByName("CUSTOMER")
            .orElseThrow(() -> 
                new RoleNotFoundException("CUSTOMER")
            );

        UserRoleId userRoleId = new UserRoleId(
            user.getId(),
            customerRole.getId()
        );

        if (userRoleRepository.existsById(userRoleId)) {
            throw new UserRoleAlreadyAssignedException(
                user.getUsername(), 
                customerRole.getName()
            );
        }

        userRoleRepository.save(
            userRoleMapper.toEntity(user, customerRole)
        );
    }
}
