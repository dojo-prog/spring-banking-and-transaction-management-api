package com.doj0.bank_management_api.security.auth.dto.response;

import com.doj0.bank_management_api.security.user.dto.response.UserResponse;

public record AuthResponse(

    UserResponse user,

    TokenResponse tokens
) {}
