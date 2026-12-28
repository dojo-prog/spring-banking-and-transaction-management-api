package com.doj0.bank_management_api.security.user.service;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.common.exception.custom.user.UserEmailAlreadyExistsException;
import com.doj0.bank_management_api.common.exception.custom.user.UserNotFoundException;
import com.doj0.bank_management_api.common.exception.custom.user.UsernameAlreadyExistsException;
import com.doj0.bank_management_api.security.role.entity.Role;
import com.doj0.bank_management_api.security.user.dto.request.RegisterUserRequest;
import com.doj0.bank_management_api.security.user.dto.request.UpdateUserStatusRequest;
import com.doj0.bank_management_api.security.user.dto.request.UserSearchRequest;
import com.doj0.bank_management_api.security.user.entity.User;
import com.doj0.bank_management_api.security.user.mappers.UserMapper;
import com.doj0.bank_management_api.security.user.repository.UserRepository;
import com.doj0.bank_management_api.security.user.repository.UserRoleRepository;
import com.doj0.bank_management_api.security.user.specification.UserSpecification;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminUserService {

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;

    private final PasswordEncoder passwordEncoder;

    private final UserMapper userMapper;


    public Page<User> getUsers(
        UserSearchRequest req
    ) {
        Specification<User> spec = (root, query, cb) -> cb.conjunction();

        if (req.getKeyword() != null) {
            spec = spec.and(
                UserSpecification.hasKeyword(req.getKeyword())
            );
        }

        if (req.getStatus() != null) {
            spec = spec.and(
                UserSpecification.hasStatus(req.getStatus())
            );
        }

        Pageable pageable = PageRequest.of(
            req.getPage(),
            req.getSize(),
            Sort.by(
                req.getDirection(),
                req.getSortBy().getField()
            )
        );

        return userRepository.findAll(spec, pageable);
    }

    public User getUserById(UUID id) {
        return userRepository.findById(id)
            .orElseThrow(() -> 
                new UserNotFoundException(id)
            );
    }

    public User registerUser(
        RegisterUserRequest req
    ) {

        if (!req.getPassword().equals(req.getConfirmPassword())) {
            throw new IllegalArgumentException(
                "Passwords don't match"
            );
        }

        String username = req.getUsername()
            .trim();

        String email = req.getEmail()
            .trim()
            .toLowerCase(Locale.ROOT);

        if (userRepository.existsByUsername(username)) {
            throw new UsernameAlreadyExistsException(
                "This username is already registered"
            );
        }

        if (userRepository.existsByEmail(email)) {
            throw new UserEmailAlreadyExistsException(
                "This email is already registered"
            );
        }

        return userRepository.save(
            userMapper.toEntity(
                req, 
                passwordEncoder.encode(req.getPassword())
            )
        );
    }

    @Transactional
    public User updateUserStatus(
        UUID id, 
        UpdateUserStatusRequest req
    ) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> 
                new UserNotFoundException(id)
            );

        user.setStatus(req.getNewStatus());

        return user;
    }

    public List<Role> getUserRoles(
        UUID id
    ) {
        userRepository.findById(id)
            .orElseThrow(() -> 
                new UserNotFoundException(id)
            );

        return userRoleRepository.findUserRoles(id);
    }
}
