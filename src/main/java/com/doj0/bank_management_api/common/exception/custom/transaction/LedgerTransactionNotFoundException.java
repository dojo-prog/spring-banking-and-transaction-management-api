package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class LedgerTransactionNotFoundException extends ResourceNotFoundException {

	public LedgerTransactionNotFoundException(Object identifier) {
		super("Ledger transaction", identifier);
	}
}
