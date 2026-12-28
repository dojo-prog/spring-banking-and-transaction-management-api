package com.doj0.bank_management_api.customer.mappers;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.customer.dto.reference.CustomerAddressReference;
import com.doj0.bank_management_api.customer.dto.request.RegisterAddressRequest;
import com.doj0.bank_management_api.customer.dto.request.UpdateCustomerAddressRequest;
import com.doj0.bank_management_api.customer.dto.response.CustomerAddressResponse;
import com.doj0.bank_management_api.customer.entity.CustomerAddress;

@Component
public class CustomerAddressMapper {

    public CustomerAddress toEntity(RegisterAddressRequest request) {
        CustomerAddress entity = new CustomerAddress();
        entity.setAddressLine(request.getAddressLine());
        entity.setBarangay(request.getBarangay());
        entity.setCity(request.getCity());
        entity.setProvince(request.getProvince());
        entity.setRegion(request.getRegion());
        return entity;
    }

    public void updateEntity(
        UpdateCustomerAddressRequest request,
        CustomerAddress entity
    ) {
        entity.setAddressLine(request.getAddressLine());
        entity.setBarangay(request.getBarangay());
        entity.setCity(request.getCity());
        entity.setProvince(request.getProvince());
        entity.setRegion(request.getRegion());
    }

    public CustomerAddressResponse toResponse(CustomerAddress entity) {
        if (entity == null) {
            return null;
        }

        return new CustomerAddressResponse(
            entity.getId(),
            entity.getAddressLine(),
            entity.getBarangay(),
            entity.getCity(),
            entity.getProvince(),
            entity.getRegion()
        );
    }

    public CustomerAddressReference toReference(CustomerAddress entity) {
        if (entity == null) {
            return null;
        }

        return new CustomerAddressReference(
            entity.getId(),
            entity.getAddressLine(),
            entity.getBarangay(),
            entity.getCity(),
            entity.getProvince(),
            entity.getRegion()
        );
    }
}
