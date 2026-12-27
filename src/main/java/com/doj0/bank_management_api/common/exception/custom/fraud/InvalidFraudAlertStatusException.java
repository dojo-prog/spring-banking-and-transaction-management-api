package com.doj0.bank_management_api.common.exception.custom.fraud;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidFraudAlertStatusException extends InvalidRequestException {

	public InvalidFraudAlertStatusException(String status) {
		super("Unsupported fraud alert status: " + status);
	}
}
