package com.doj0.bank_management_api.common.exception.custom.account;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class BankAccountClosedException extends BusinessRuleException {

	public BankAccountClosedException(Object accountId) {
		super("Bank account is closed: " + accountId);
	}
}
