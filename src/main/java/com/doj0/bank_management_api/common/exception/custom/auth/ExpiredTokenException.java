package com.doj0.bank_management_api.common.exception.custom.auth;

import com.doj0.bank_management_api.common.exception.custom.UnauthorizedException;

public class ExpiredTokenException extends UnauthorizedException {

	public ExpiredTokenException() {
		super("Authentication token has expired.");
	}

	public ExpiredTokenException(String message) {
		super(message);
	}
}
