package com.doj0.bank_management_api.common.exception.custom.limit;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class TransactionLimitUsageAlreadyExistsException extends ConflictException {

	public TransactionLimitUsageAlreadyExistsException(Object limitId, Object periodStart) {
		super("Transaction limit usage already exists for limit " + limitId
				+ " and period starting " + periodStart + ".");
	}
}
