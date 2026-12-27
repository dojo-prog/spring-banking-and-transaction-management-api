package com.doj0.bank_management_api.common.exception.custom.statement;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class StatementNotFoundException extends ResourceNotFoundException {

	public StatementNotFoundException(Object accountId, Object period) {
		super("Statement not found for account " + accountId + " and period " + period + ".");
	}
}
