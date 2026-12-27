package com.doj0.bank_management_api.common.exception.custom.fraud;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class FraudAlertAlreadyResolvedException extends BusinessRuleException {

	public FraudAlertAlreadyResolvedException(Object alertId, String currentStatus) {
		super("Fraud alert " + alertId + " is already resolved with status " + currentStatus + ".");
	}
}
