package com.doj0.bank_management_api.common.exception.custom.statement;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class StatementNotAvailableException extends BusinessRuleException {

	public StatementNotAvailableException(Object accountId, Object period) {
		super("Statement is not available for account " + accountId + " and period " + period + ".");
	}
}
