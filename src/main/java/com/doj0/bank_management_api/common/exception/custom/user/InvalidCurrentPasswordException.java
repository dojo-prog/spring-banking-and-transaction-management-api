package com.doj0.bank_management_api.common.exception.custom.user;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class InvalidCurrentPasswordException extends BusinessRuleException {

	public InvalidCurrentPasswordException() {
		super("Current password is incorrect.");
	}
}
