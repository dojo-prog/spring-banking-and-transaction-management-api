package com.doj0.bank_management_api.common.exception.custom.auth;

import com.doj0.bank_management_api.common.exception.custom.UnauthorizedException;

public class InvalidTokenException extends UnauthorizedException {

	public InvalidTokenException() {
		super("Invalid authentication token.");
	}

	public InvalidTokenException(String message) {
		super(message);
	}

	public InvalidTokenException(String message, Throwable cause) {
		super(message, cause);
	}
}
