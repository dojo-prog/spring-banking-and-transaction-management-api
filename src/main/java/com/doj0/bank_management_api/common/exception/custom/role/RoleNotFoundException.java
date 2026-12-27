package com.doj0.bank_management_api.common.exception.custom.role;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class RoleNotFoundException extends ResourceNotFoundException {

	public RoleNotFoundException(Object identifier) {
		super("Role", identifier);
	}
}
