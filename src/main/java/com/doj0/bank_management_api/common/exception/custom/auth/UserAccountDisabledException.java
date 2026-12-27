package com.doj0.bank_management_api.common.exception.custom.auth;

import com.doj0.bank_management_api.common.exception.custom.ForbiddenException;

public class UserAccountDisabledException extends ForbiddenException {

	public UserAccountDisabledException(String username) {
		super("User account is disabled: " + username);
	}
}
