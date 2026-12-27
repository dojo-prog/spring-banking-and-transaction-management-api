package com.doj0.bank_management_api.common.exception.custom.role;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class PermissionNotFoundException extends ResourceNotFoundException {

	public PermissionNotFoundException(Object identifier) {
		super("Permission", identifier);
	}
}
