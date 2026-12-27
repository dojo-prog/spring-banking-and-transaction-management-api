package com.doj0.bank_management_api.common.exception.custom.fraud;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class DuplicateFraudRuleTypeException extends ConflictException {

	public DuplicateFraudRuleTypeException(String type) {
		super("Fraud rule already exists for type: " + type);
	}
}
