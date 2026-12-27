package com.doj0.bank_management_api.common.exception.custom.fraud;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class FraudRuleInUseException extends ConflictException {

	public FraudRuleInUseException(Object ruleId) {
		super("Fraud rule is referenced by existing fraud alerts and cannot be deleted: " + ruleId);
	}
}
