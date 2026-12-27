package com.doj0.bank_management_api.common.exception.custom.user;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class WeakPasswordException extends InvalidRequestException {

	public WeakPasswordException() {
		super("Password does not meet the required security policy.");
	}

	public WeakPasswordException(String message) {
		super(message);
	}
}
