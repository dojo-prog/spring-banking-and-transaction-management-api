package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidTransactionStatusException extends InvalidRequestException {

	public InvalidTransactionStatusException(String status) {
		super("Unsupported transaction status: " + status);
	}
}
