package com.doj0.bank_management_api.common.exception.custom.role;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class RoleAlreadyExistsException extends ConflictException {

	public RoleAlreadyExistsException(String roleName) {
		super("Role already exists: " + roleName);
	}
}
