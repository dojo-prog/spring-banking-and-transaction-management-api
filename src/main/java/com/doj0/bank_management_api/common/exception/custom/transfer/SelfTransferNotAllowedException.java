package com.doj0.bank_management_api.common.exception.custom.transfer;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class SelfTransferNotAllowedException extends InvalidRequestException {

	public SelfTransferNotAllowedException(Object accountId) {
		super("Sender and recipient accounts must be different: " + accountId);
	}
}
