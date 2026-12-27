package com.doj0.bank_management_api.common.exception.custom.user;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidUserStatusException extends InvalidRequestException {

	public InvalidUserStatusException(String status) {
		super("Unsupported user status: " + status);
	}
}
