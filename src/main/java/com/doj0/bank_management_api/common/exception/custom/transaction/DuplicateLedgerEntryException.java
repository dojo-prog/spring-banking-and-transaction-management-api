package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class DuplicateLedgerEntryException extends ConflictException {

	public DuplicateLedgerEntryException(Object transactionId, Object accountId) {
		super("Ledger entry already exists for transaction " + transactionId + " and account " + accountId + ".");
	}
}
