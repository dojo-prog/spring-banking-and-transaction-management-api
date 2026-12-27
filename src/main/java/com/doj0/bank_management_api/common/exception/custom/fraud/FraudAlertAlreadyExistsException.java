package com.doj0.bank_management_api.common.exception.custom.fraud;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class FraudAlertAlreadyExistsException extends ConflictException {

	public FraudAlertAlreadyExistsException(Object accountId, Object transactionId, Object ruleId) {
		super("Fraud alert already exists for account " + accountId + ", transaction " + transactionId
				+ ", and rule " + ruleId + ".");
	}
}
