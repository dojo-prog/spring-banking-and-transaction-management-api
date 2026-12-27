package com.doj0.bank_management_api.common.exception.custom.fraud;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidFraudRiskLevelException extends InvalidRequestException {

	public InvalidFraudRiskLevelException(String riskLevel) {
		super("Unsupported fraud alert risk level: " + riskLevel);
	}
}
