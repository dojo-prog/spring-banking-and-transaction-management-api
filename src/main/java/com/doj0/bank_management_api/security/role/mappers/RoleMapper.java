package com.doj0.bank_management_api.security.role.mappers;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.security.role.dto.reference.RoleReference;
import com.doj0.bank_management_api.security.role.dto.response.RoleResponse;
import com.doj0.bank_management_api.security.role.entity.Role;

@Component
public class RoleMapper {

    public RoleResponse toResponse(Role entity) {
        if (entity == null) {
            return null;
        }

        return new RoleResponse(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }

    public RoleReference toReference(Role entity) {
        if (entity == null) {
            return null;
        }

        return new RoleReference(
            entity.getId(),
            entity.getName()
        );
    }
}
