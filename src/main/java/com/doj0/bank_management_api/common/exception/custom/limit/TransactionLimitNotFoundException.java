package com.doj0.bank_management_api.common.exception.custom.limit;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class TransactionLimitNotFoundException extends ResourceNotFoundException {

	public TransactionLimitNotFoundException(Object identifier) {
		super("Transaction limit", identifier);
	}
}
