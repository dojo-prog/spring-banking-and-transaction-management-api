package com.doj0.bank_management_api.common.exception.custom.account;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class BankAccountFrozenException extends BusinessRuleException {

	public BankAccountFrozenException(Object accountId) {
		super("Bank account is frozen: " + accountId);
	}
}
