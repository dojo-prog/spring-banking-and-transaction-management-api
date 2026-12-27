package com.doj0.bank_management_api.common.exception.custom.auth;

import com.doj0.bank_management_api.common.exception.custom.UnauthorizedException;

public class InvalidCredentialsException extends UnauthorizedException {

	public InvalidCredentialsException() {
		super("Invalid username or password.");
	}

	public InvalidCredentialsException(String message) {
		super(message);
	}
}
