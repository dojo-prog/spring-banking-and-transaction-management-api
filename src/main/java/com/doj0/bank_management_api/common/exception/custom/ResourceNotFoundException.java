package com.doj0.bank_management_api.common.exception.custom;

public abstract class ResourceNotFoundException extends BankManagementException {

	protected ResourceNotFoundException(String resourceName, Object identifier) {
		super(resourceName + " not found with identifier: " + identifier);
	}

	protected ResourceNotFoundException(String message) {
		super(message);
	}

	protected ResourceNotFoundException(String message, Throwable cause) {
		super(message, cause);
	}
}
