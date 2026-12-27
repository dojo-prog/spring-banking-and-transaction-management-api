package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidLedgerEntryTypeException extends InvalidRequestException {

	public InvalidLedgerEntryTypeException(String type) {
		super("Unsupported ledger entry type: " + type);
	}
}
