package com.doj0.bank_management_api.common.exception.custom.limit;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class TransactionLimitInUseException extends ConflictException {

	public TransactionLimitInUseException(Object limitId) {
		super("Transaction limit is referenced by existing usages and cannot be deleted: " + limitId);
	}
}
