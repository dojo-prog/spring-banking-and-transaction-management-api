package com.doj0.bank_management_api.common.exception.custom.role;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class RolePermissionAlreadyAssignedException extends ConflictException {

	public RolePermissionAlreadyAssignedException(String roleName, String permissionName) {
		super("Role permission assignment already exists for role '" + roleName
				+ "' and permission '" + permissionName + "'.");
	}
}
