package com.doj0.bank_management_api.common.exception.custom.account;

import com.doj0.bank_management_api.common.exception.custom.ForbiddenException;

public class AccountOwnershipException extends ForbiddenException {

	public AccountOwnershipException(Object accountId, Object customerId) {
		super("Bank account " + accountId + " does not belong to customer " + customerId + ".");
	}
}
