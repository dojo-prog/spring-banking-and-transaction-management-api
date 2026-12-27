package com.doj0.bank_management_api.common.exception.custom.limit;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class TransactionLimitAlreadyExistsException extends ConflictException {

	public TransactionLimitAlreadyExistsException(Object accountId, String type, String period) {
		super("Transaction limit already exists for account " + accountId + ", type " + type
				+ ", and period " + period + ".");
	}
}
