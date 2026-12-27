package com.doj0.bank_management_api.common.exception.custom.account;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class BankAccountNotActiveException extends BusinessRuleException {

	public BankAccountNotActiveException(Object accountId) {
		super("Bank account is not active: " + accountId);
	}

	public BankAccountNotActiveException(Object accountId, String currentStatus) {
		super("Bank account " + accountId + " is not active. Current status: " + currentStatus + ".");
	}
}
