package com.doj0.bank_management_api.common.exception.custom.auth;

import com.doj0.bank_management_api.common.exception.custom.ForbiddenException;

public class UserAccountLockedException extends ForbiddenException {

	public UserAccountLockedException(String username) {
		super("User account is locked: " + username);
	}
}
