package com.doj0.bank_management_api.common.exception.custom.fraud;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class FraudAlertNotFoundException extends ResourceNotFoundException {

	public FraudAlertNotFoundException(Object identifier) {
		super("Fraud alert", identifier);
	}
}
