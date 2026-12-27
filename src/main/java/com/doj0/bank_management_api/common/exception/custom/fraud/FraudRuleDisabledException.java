package com.doj0.bank_management_api.common.exception.custom.fraud;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class FraudRuleDisabledException extends BusinessRuleException {

	public FraudRuleDisabledException(Object ruleId) {
		super("Fraud rule is disabled: " + ruleId);
	}
}
