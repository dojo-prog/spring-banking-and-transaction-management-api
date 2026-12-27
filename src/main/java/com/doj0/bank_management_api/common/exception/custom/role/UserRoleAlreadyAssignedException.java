package com.doj0.bank_management_api.common.exception.custom.role;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class UserRoleAlreadyAssignedException extends ConflictException {

	public UserRoleAlreadyAssignedException(String username, String roleName) {
		super("User role assignment already exists for user '" + username + "' and role '" + roleName + "'.");
	}
}
