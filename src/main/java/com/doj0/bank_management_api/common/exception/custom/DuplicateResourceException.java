package com.doj0.bank_management_api.common.exception.custom;

public class DuplicateResourceException extends ConflictException {

	public DuplicateResourceException(String resourceName) {
		super(resourceName + " already exists.");
	}

	public DuplicateResourceException(String resourceName, Object identifier) {
		super(resourceName + " already exists with identifier: " + identifier);
	}
}
