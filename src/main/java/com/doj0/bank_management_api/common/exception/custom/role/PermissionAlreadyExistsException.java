package com.doj0.bank_management_api.common.exception.custom.role;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class PermissionAlreadyExistsException extends ConflictException {

	public PermissionAlreadyExistsException(String permissionName) {
		super("Permission already exists: " + permissionName);
	}
}
