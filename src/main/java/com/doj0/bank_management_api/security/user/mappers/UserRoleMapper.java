package com.doj0.bank_management_api.security.user.mappers;

import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.security.role.entity.Role;
import com.doj0.bank_management_api.security.role.mappers.RoleMapper;
import com.doj0.bank_management_api.security.user.dto.response.UserRoleResponse;
import com.doj0.bank_management_api.security.user.entity.User;
import com.doj0.bank_management_api.security.user.entity.UserRole;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserRoleMapper {

    private final UserMapper userMapper;
    private final RoleMapper roleMapper;

    public UserRole toEntity(User user, Role role) {
        UserRole entity = new UserRole();
        entity.setUser(user);
        entity.setRole(role);
        return entity;
    }

    public UserRoleResponse toResponse(UserRole entity) {
        if (entity == null) {
            return null;
        }

        return new UserRoleResponse(
            userMapper.toReference(entity.getUser()),
            roleMapper.toReference(entity.getRole())
        );
    }
}
