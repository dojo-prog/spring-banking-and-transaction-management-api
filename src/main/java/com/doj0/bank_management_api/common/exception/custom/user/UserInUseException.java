package com.doj0.bank_management_api.common.exception.custom.user;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class UserInUseException extends ConflictException {

	public UserInUseException(Object userId) {
		super("User is referenced by existing records and cannot be deleted: " + userId);
	}
}
