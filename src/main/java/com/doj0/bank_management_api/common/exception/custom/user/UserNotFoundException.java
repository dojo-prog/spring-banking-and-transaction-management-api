package com.doj0.bank_management_api.common.exception.custom.user;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class UserNotFoundException extends ResourceNotFoundException {

	public UserNotFoundException(Object identifier) {
		super("User", identifier);
	}
}
