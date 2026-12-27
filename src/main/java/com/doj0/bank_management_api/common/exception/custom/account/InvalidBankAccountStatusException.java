package com.doj0.bank_management_api.common.exception.custom.account;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidBankAccountStatusException extends InvalidRequestException {

	public InvalidBankAccountStatusException(String status) {
		super("Unsupported bank account status: " + status);
	}
}
