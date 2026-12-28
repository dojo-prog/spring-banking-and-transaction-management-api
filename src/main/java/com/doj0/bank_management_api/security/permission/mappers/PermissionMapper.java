package com.doj0.bank_management_api.security.permission.mappers;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.security.permission.dto.reference.PermissionReference;
import com.doj0.bank_management_api.security.permission.dto.response.PermissionResponse;
import com.doj0.bank_management_api.security.permission.entity.Permission;

@Component
public class PermissionMapper {

    public PermissionResponse toResponse(Permission entity) {
        if (entity == null) {
            return null;
        }

        return new PermissionResponse(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }

    public PermissionReference toReference(Permission entity) {
        if (entity == null) {
            return null;
        }

        return new PermissionReference(
            entity.getId(),
            entity.getName()
        );
    }
}
