package com.doj0.bank_management_api.common.exception.custom;

public abstract class OperationFailedException extends BankManagementException {

	protected OperationFailedException(String message) {
		super(message);
	}

	protected OperationFailedException(String message, Throwable cause) {
		super(message, cause);
	}
}
