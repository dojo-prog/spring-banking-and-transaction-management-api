package com.doj0.bank_management_api.common.exception.custom.user;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class UsernameAlreadyExistsException extends ConflictException {

	public UsernameAlreadyExistsException(String username) {
		super("Username already exists: " + username);
	}
}
