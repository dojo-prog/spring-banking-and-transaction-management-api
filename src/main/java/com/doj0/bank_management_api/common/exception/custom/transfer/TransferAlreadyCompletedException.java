package com.doj0.bank_management_api.common.exception.custom.transfer;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class TransferAlreadyCompletedException extends BusinessRuleException {

	public TransferAlreadyCompletedException(Object transferId) {
		super("Fund transfer is already completed: " + transferId);
	}
}
