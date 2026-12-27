package com.doj0.bank_management_api.common.exception.custom.account;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class BankAccountNumberAlreadyExistsException extends ConflictException {

	public BankAccountNumberAlreadyExistsException(String accountNumber) {
		super("Bank account number already exists: " + accountNumber);
	}
}
