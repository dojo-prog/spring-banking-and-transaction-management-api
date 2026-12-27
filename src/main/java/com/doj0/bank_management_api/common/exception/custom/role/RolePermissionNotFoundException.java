package com.doj0.bank_management_api.common.exception.custom.role;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class RolePermissionNotFoundException extends ResourceNotFoundException {

	public RolePermissionNotFoundException(String roleName, String permissionName) {
		super("Permission '" + permissionName + "' is not assigned to role '" + roleName + "'.");
	}
}
