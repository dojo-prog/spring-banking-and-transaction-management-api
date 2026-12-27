package com.doj0.bank_management_api.common.exception.custom.limit;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class TransactionLimitDisabledException extends BusinessRuleException {

	public TransactionLimitDisabledException(Object limitId) {
		super("Transaction limit is disabled: " + limitId);
	}
}
