package com.doj0.bank_management_api.security.role.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.security.role.entity.Role;
import com.doj0.bank_management_api.security.role.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminRoleService {

    private final RoleRepository roleRepository;

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
}
