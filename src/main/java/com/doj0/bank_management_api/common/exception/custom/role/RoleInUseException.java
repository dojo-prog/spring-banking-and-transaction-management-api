package com.doj0.bank_management_api.common.exception.custom.role;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class RoleInUseException extends ConflictException {

	public RoleInUseException(String roleName) {
		super("Role is assigned to one or more users and cannot be deleted: " + roleName);
	}
}
