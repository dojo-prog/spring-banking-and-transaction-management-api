package com.doj0.bank_management_api.security.user.mappers;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.customer.dto.reference.CustomerReference;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.security.user.dto.reference.UserReference;
import com.doj0.bank_management_api.security.user.dto.request.RegisterUserRequest;
import com.doj0.bank_management_api.security.user.dto.response.UserResponse;
import com.doj0.bank_management_api.security.user.entity.User;

@Component
public class UserMapper {

    public User toEntity(
        RegisterUserRequest request,
        String passwordHash
    ) {
        User entity = new User();
        entity.setUsername(request.getUsername());
        entity.setEmail(request.getEmail());
        entity.setPasswordHash(passwordHash);
        return entity;
    }

    public User toEntity(
        RegisterUserRequest request,
        String passwordHash,
        Customer customer
    ) {
        User entity = toEntity(request, passwordHash);
        entity.setCustomer(customer);
        return entity;
    }

    public UserResponse toResponse(User entity) {
        if (entity == null) {
            return null;
        }

        CustomerReference customer = null;
        if (entity.getCustomer() != null) {
            Customer entityCustomer = entity.getCustomer();
            customer = new CustomerReference(
                entityCustomer.getId(),
                entityCustomer.getCustomerNumber(),
                entityCustomer.getFirstName(),
                entityCustomer.getLastName(),
                entityCustomer.getEmail()
            );
        }

        return new UserResponse(
            entity.getId(),
            customer,
            entity.getUsername(),
            entity.getEmail(),
            entity.getStatus(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }

    public UserReference toReference(User entity) {
        if (entity == null) {
            return null;
        }

        return new UserReference(
            entity.getId(),
            entity.getUsername(),
            entity.getEmail()
        );
    }
}
