package com.doj0.bank_management_api.common.exception.custom.account;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class BankAccountInUseException extends ConflictException {

	public BankAccountInUseException(Object accountId) {
		super("Bank account is referenced by existing records and cannot be deleted: " + accountId);
	}
}
