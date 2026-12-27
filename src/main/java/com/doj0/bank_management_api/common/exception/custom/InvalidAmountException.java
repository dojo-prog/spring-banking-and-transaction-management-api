package com.doj0.bank_management_api.common.exception.custom;

public class InvalidAmountException extends InvalidRequestException {

	public InvalidAmountException() {
		super("Amount must be greater than zero.");
	}

	public InvalidAmountException(String message) {
		super(message);
	}
}
