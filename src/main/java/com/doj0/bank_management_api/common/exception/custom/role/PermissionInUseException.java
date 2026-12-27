package com.doj0.bank_management_api.common.exception.custom.role;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class PermissionInUseException extends ConflictException {

	public PermissionInUseException(Object permissionId) {
		super("Permission is referenced by existing roles and cannot be deleted: " + permissionId);
	}
}
