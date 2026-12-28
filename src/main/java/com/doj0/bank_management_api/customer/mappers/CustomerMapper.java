package com.doj0.bank_management_api.customer.mappers;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.customer.dto.reference.CustomerReference;
import com.doj0.bank_management_api.customer.dto.request.RegisterCustomerRequest;
import com.doj0.bank_management_api.customer.dto.request.UpdateCustomerStatusRequest;
import com.doj0.bank_management_api.customer.dto.response.CustomerResponse;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.customer.entity.CustomerAddress;
import com.doj0.bank_management_api.security.user.dto.reference.UserReference;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CustomerMapper {

    private final CustomerAddressMapper customerAddressMapper;

    public Customer toEntity(
        RegisterCustomerRequest request,
        String customerNumber
    ) {
        CustomerAddress address = request.getAddress() == null
            ? null
            : customerAddressMapper.toEntity(request.getAddress());

        return toEntity(request, address, customerNumber);
    }

    public Customer toEntity(
        RegisterCustomerRequest request,
        CustomerAddress address,
        String customerNumber
    ) {
        Customer entity = new Customer();

        entity.setCustomerNumber(customerNumber);
        entity.setFirstName(request.getFirstName());
        entity.setLastName(request.getLastName());
        entity.setEmail(request.getEmail());
        entity.setPhoneNumber(request.getPhoneNumber());
        entity.setDateOfBirth(request.getDateOfBirth());
        entity.setAddress(address);

        return entity;
    }

    public void updateStatus(
        UpdateCustomerStatusRequest request,
        Customer entity
    ) {
        entity.setStatus(request.getNewStatus());
    }

    public CustomerResponse toResponse(Customer entity) {
        if (entity == null) {
            return null;
        }

        UserReference user = null;
        if (entity.getUser() != null) {
            user = new UserReference(
                entity.getUser().getId(),
                entity.getUser().getUsername(),
                entity.getUser().getEmail()
            );
        }

        return new CustomerResponse(
            entity.getId(),
            entity.getCustomerNumber(),
            entity.getFirstName(),
            entity.getLastName(),
            entity.getEmail(),
            entity.getPhoneNumber(),
            entity.getDateOfBirth(),
            customerAddressMapper.toReference(entity.getAddress()),
            entity.getStatus(),
            user,
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }

    public CustomerReference toReference(Customer entity) {
        if (entity == null) {
            return null;
        }

        return new CustomerReference(
            entity.getId(),
            entity.getCustomerNumber(),
            entity.getFirstName(),
            entity.getLastName(),
            entity.getEmail()
        );
    }
}
