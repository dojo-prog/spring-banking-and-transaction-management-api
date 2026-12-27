package com.doj0.bank_management_api.common.exception.custom.auth;

import com.doj0.bank_management_api.common.exception.custom.ForbiddenException;

public class PermissionDeniedException extends ForbiddenException {

	public PermissionDeniedException() {
		super("You do not have permission to perform this action.");
	}

	public PermissionDeniedException(String permission) {
		super("Missing required permission: " + permission);
	}
}
