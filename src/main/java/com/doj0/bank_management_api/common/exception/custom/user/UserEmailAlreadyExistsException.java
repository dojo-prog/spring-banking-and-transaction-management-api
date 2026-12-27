package com.doj0.bank_management_api.common.exception.custom.user;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class UserEmailAlreadyExistsException extends ConflictException {

	public UserEmailAlreadyExistsException(String email) {
		super("User email already exists: " + email);
	}
}
