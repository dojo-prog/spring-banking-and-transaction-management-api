package com.doj0.bank_management_api.common.exception.custom;

public abstract class BankManagementException extends RuntimeException {

	protected BankManagementException(String message) {
		super(message);
	}

	protected BankManagementException(String message, Throwable cause) {
		super(message, cause);
	}
}
