package com.doj0.bank_management_api.security.auth.service;

import java.util.Locale;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.doj0.bank_management_api.security.auth.dto.request.LoginRequest;
import com.doj0.bank_management_api.security.auth.dto.request.RefreshTokenRequest;
import com.doj0.bank_management_api.security.auth.dto.response.AuthResponse;
import com.doj0.bank_management_api.security.auth.dto.response.TokenResponse;
import com.doj0.bank_management_api.security.jwt.service.JwtService;
import com.doj0.bank_management_api.security.refresh_token.service.RefreshTokenService;
import com.doj0.bank_management_api.security.user.entity.User;
import com.doj0.bank_management_api.security.user.mappers.UserMapper;
import com.doj0.bank_management_api.security.user.repository.UserRepository;
import com.doj0.bank_management_api.security.user_detail.model.CustomUserDetails;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService; 

    private final RefreshTokenService refreshTokenService;
    private final JwtService jwtService;

    private final UserMapper userMapper;

    @Transactional
    public User getCurrentUser(
        Authentication authentication
    ) {
        CustomUserDetails userDetails = 
            (CustomUserDetails) authentication.getPrincipal();

        return  userDetails.getUser();
    }

    public AuthResponse login(
        LoginRequest req
    ) {

        String email = req.getEmail()
            .trim()
            .toLowerCase(Locale.ROOT);

        User userByEmail = userRepository.findByEmail(email)
            .orElseThrow(() -> 
                new UsernameNotFoundException(email)
            );

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                userByEmail.getUsername(), 
                req.getPassword()
            )
        );

        CustomUserDetails userDetails = 
            (CustomUserDetails) userDetailsService
                .loadUserByUsername(userByEmail.getUsername());

        User user = userDetails.getUser();

        return new AuthResponse(
            userMapper.toResponse(user),
            generateTokens(user)
        );
    }

    @Transactional
    public TokenResponse refresh(
        RefreshTokenRequest req
    ) {
        User user = refreshTokenService.rotate(req.getRefreshToken());
        return generateTokens(user);
    }

    @Transactional
    public void logout(
        RefreshTokenRequest req
    ) {
        refreshTokenService.revoke(
            req.getRefreshToken()
        );
    }


    // Helper

    private TokenResponse generateTokens(User user) {
        UserDetails userDetails = userDetailsService
            .loadUserByUsername(user.getUsername());

        return new TokenResponse(
            jwtService.generateAccessToken(userDetails),
            refreshTokenService.create(user),
            "Bearer"
        );
    }
}
