package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class LedgerEntryNotFoundException extends ResourceNotFoundException {

	public LedgerEntryNotFoundException(Object identifier) {
		super("Ledger entry", identifier);
	}
}
