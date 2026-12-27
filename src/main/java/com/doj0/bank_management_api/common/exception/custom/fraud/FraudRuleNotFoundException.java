package com.doj0.bank_management_api.common.exception.custom.fraud;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class FraudRuleNotFoundException extends ResourceNotFoundException {

	public FraudRuleNotFoundException(Object identifier) {
		super("Fraud rule", identifier);
	}
}
