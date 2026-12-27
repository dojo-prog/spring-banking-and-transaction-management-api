package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class LedgerTransactionInUseException extends ConflictException {

	public LedgerTransactionInUseException(Object transactionId) {
		super("Ledger transaction is referenced by existing records and cannot be deleted: " + transactionId);
	}
}
