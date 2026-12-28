package com.doj0.bank_management_api.security.auth.dto.response;

public record TokenResponse(

    String accessToken, 

    String refreshToken, 

    String type
) {}
