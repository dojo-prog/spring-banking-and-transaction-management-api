package com.doj0.bank_management_api.common.exception.custom.fraud;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;
import java.math.BigDecimal;

public class InvalidFraudRuleThresholdException extends InvalidRequestException {

	public InvalidFraudRuleThresholdException(String message) {
		super(message);
	}

	public InvalidFraudRuleThresholdException(String ruleType, BigDecimal threshold) {
		super("Invalid threshold " + threshold + " for fraud rule type: " + ruleType);
	}
}
