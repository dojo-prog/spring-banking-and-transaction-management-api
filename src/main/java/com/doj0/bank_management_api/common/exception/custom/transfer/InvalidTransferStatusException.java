package com.doj0.bank_management_api.common.exception.custom.transfer;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidTransferStatusException extends InvalidRequestException {

	public InvalidTransferStatusException(String status) {
		super("Unsupported fund transfer status: " + status);
	}
}
