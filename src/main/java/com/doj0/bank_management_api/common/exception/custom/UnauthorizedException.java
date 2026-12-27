package com.doj0.bank_management_api.common.exception.custom;

public abstract class UnauthorizedException extends BankManagementException {

	protected UnauthorizedException(String message) {
		super(message);
	}

	protected UnauthorizedException(String message, Throwable cause) {
		super(message, cause);
	}
}
