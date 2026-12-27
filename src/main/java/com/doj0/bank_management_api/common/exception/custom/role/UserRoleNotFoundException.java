package com.doj0.bank_management_api.common.exception.custom.role;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class UserRoleNotFoundException extends ResourceNotFoundException {

	public UserRoleNotFoundException(String username, String roleName) {
		super("Role '" + roleName + "' is not assigned to user '" + username + "'.");
	}
}
