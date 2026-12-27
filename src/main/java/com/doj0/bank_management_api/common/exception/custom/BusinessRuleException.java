package com.doj0.bank_management_api.common.exception.custom;

public abstract class BusinessRuleException extends BankManagementException {

	protected BusinessRuleException(String message) {
		super(message);
	}

	protected BusinessRuleException(String message, Throwable cause) {
		super(message, cause);
	}
}
