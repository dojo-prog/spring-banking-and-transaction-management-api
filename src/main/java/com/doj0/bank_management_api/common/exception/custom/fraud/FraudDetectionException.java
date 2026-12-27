package com.doj0.bank_management_api.common.exception.custom.fraud;

import com.doj0.bank_management_api.common.exception.custom.OperationFailedException;

public class FraudDetectionException extends OperationFailedException {

	public FraudDetectionException(String message) {
		super(message);
	}

	public FraudDetectionException(Object transactionId, Throwable cause) {
		super("Fraud detection failed for transaction " + transactionId + ".", cause);
	}
}
