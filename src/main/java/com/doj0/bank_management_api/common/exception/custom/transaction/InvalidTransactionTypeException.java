package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidTransactionTypeException extends InvalidRequestException {

	public InvalidTransactionTypeException(String type) {
		super("Unsupported transaction type: " + type);
	}
}
