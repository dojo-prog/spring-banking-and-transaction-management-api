package com.doj0.bank_management_api.common.exception.custom.limit;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidTransactionLimitTypeException extends InvalidRequestException {

	public InvalidTransactionLimitTypeException(String type) {
		super("Unsupported transaction limit type: " + type);
	}
}
