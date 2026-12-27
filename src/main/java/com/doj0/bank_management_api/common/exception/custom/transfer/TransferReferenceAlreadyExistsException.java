package com.doj0.bank_management_api.common.exception.custom.transfer;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class TransferReferenceAlreadyExistsException extends ConflictException {

	public TransferReferenceAlreadyExistsException(Object referenceNumber) {
		super("Transfer reference number already exists: " + referenceNumber);
	}
}
