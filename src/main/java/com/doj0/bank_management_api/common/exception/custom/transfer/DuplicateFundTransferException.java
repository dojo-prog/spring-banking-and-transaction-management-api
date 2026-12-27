package com.doj0.bank_management_api.common.exception.custom.transfer;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class DuplicateFundTransferException extends ConflictException {

	public DuplicateFundTransferException(Object senderAccountId, Object recipientAccountId, Object transactionId) {
		super("Fund transfer already exists for sender " + senderAccountId + ", recipient "
				+ recipientAccountId + ", and transaction " + transactionId + ".");
	}
}
