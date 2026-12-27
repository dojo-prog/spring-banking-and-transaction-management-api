package com.doj0.bank_management_api.common.exception.custom;

public abstract class ForbiddenException extends BankManagementException {

	protected ForbiddenException(String message) {
		super(message);
	}

	protected ForbiddenException(String message, Throwable cause) {
		super(message, cause);
	}
}
