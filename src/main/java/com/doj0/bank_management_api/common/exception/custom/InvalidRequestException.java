package com.doj0.bank_management_api.common.exception.custom;

public abstract class InvalidRequestException extends BankManagementException {

	protected InvalidRequestException(String message) {
		super(message);
	}

	protected InvalidRequestException(String message, Throwable cause) {
		super(message, cause);
	}
}
