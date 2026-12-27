package com.doj0.bank_management_api.common.exception.custom.account;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class InvalidBankAccountStatusTransitionException extends BusinessRuleException {

	public InvalidBankAccountStatusTransitionException(String currentStatus, String targetStatus) {
		super("Cannot transition bank account status from " + currentStatus + " to " + targetStatus + ".");
	}
}
