package com.doj0.bank_management_api.security.role.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.common.exception.custom.role.RoleNotFoundException;
import com.doj0.bank_management_api.common.exception.custom.role.UserRoleAlreadyAssignedException;
import com.doj0.bank_management_api.common.exception.custom.role.UserRoleNotFoundException;
import com.doj0.bank_management_api.common.exception.custom.user.UserNotFoundException;
import com.doj0.bank_management_api.security.role.dto.request.AddUserRoleRequest;
import com.doj0.bank_management_api.security.role.dto.request.RemoveUserRoleRequest;
import com.doj0.bank_management_api.security.role.entity.Role;
import com.doj0.bank_management_api.security.role.repository.RoleRepository;
import com.doj0.bank_management_api.security.user.entity.User;
import com.doj0.bank_management_api.security.user.entity.UserRole;
import com.doj0.bank_management_api.security.user.entity.UserRoleId;
import com.doj0.bank_management_api.security.user.mappers.UserRoleMapper;
import com.doj0.bank_management_api.security.user.repository.UserRepository;
import com.doj0.bank_management_api.security.user.repository.UserRoleRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminUserRoleService {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;

    private final UserRoleMapper userRoleMapper;

    @Transactional
    public UserRole addUserRole(
        UUID id, 
        AddUserRoleRequest req
    ) {
        Role role = roleRepository.findById(id)
            .orElseThrow(() -> 
                new RoleNotFoundException(id)
            );

        User user = userRepository.findById(req.getUserId())
            .orElseThrow(() -> 
                new UserNotFoundException(req.getUserId())
            );

        UserRoleId userRoleId = new UserRoleId(
            user.getId(),
            role.getId()
        );

        if (userRoleRepository.existsById(userRoleId)) {
            throw new UserRoleAlreadyAssignedException(
                user.getUsername(), 
                role.getName()
            );
        }

        UserRole saved = userRoleRepository.save(
            userRoleMapper.toEntity(user, role)
        );

        user.addUserRole(saved);
        role.addUserRole(saved);

        return saved;
    }

    @Transactional
    public void removeUserRole(
        UUID id, 
        RemoveUserRoleRequest req
    ) {
        Role role = roleRepository.findById(id)
            .orElseThrow(() -> 
                new RoleNotFoundException(id)
            );

        User user = userRepository.findById(req.getUserId())
            .orElseThrow(() -> 
                new UserNotFoundException(req.getUserId())
            );

        UserRole ur = userRoleRepository.findById(
                new UserRoleId(
                    user.getId(),
                    role.getId()
                )
            )
            .orElseThrow(() -> 
                new UserRoleNotFoundException(
                    user.getUsername(),
                    role.getName()
                )
            );

        user.removeUserRole(ur);
        role.removeUserRole(ur);
        userRoleRepository.delete(ur);
    } 
}
