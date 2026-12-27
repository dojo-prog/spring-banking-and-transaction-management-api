package com.doj0.bank_management_api.common.exception.custom;

public abstract class ConflictException extends BankManagementException {

	protected ConflictException(String message) {
		super(message);
	}

	protected ConflictException(String message, Throwable cause) {
		super(message, cause);
	}
}
