package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class TransactionReferenceAlreadyExistsException extends ConflictException {

	public TransactionReferenceAlreadyExistsException(Object referenceNumber) {
		super("Transaction reference number already exists: " + referenceNumber);
	}
}
