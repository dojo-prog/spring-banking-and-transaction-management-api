package com.doj0.bank_management_api.common.exception.custom.fraud;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidFraudRuleTypeException extends InvalidRequestException {

	public InvalidFraudRuleTypeException(String type) {
		super("Unsupported fraud rule type: " + type);
	}
}
