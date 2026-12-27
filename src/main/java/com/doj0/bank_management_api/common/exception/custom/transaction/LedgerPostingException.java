package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.OperationFailedException;

public class LedgerPostingException extends OperationFailedException {

	public LedgerPostingException(String message) {
		super(message);
	}

	public LedgerPostingException(String message, Throwable cause) {
		super(message, cause);
	}
}
