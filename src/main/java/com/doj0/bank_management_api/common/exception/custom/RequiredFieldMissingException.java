package com.doj0.bank_management_api.common.exception.custom;

public class RequiredFieldMissingException extends InvalidRequestException {

	public RequiredFieldMissingException(String fieldName) {
		super("Required field is missing: " + fieldName);
	}
}
