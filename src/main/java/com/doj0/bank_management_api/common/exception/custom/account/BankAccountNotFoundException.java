package com.doj0.bank_management_api.common.exception.custom.account;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class BankAccountNotFoundException extends ResourceNotFoundException {

	public BankAccountNotFoundException(Object identifier) {
		super("Bank account", identifier);
	}
}
