package com.doj0.bank_management_api.common.exception.custom;

public class ConcurrencyConflictException extends ConflictException {

	public ConcurrencyConflictException(String resourceName) {
		super(resourceName + " was modified concurrently. Please retry the operation.");
	}

	public ConcurrencyConflictException(String resourceName, Throwable cause) {
		super(resourceName + " was modified concurrently. Please retry the operation.", cause);
	}
}
