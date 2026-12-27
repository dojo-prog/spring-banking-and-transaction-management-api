package com.doj0.bank_management_api.common.exception.custom.transfer;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class TransferAlreadyCancelledException extends BusinessRuleException {

	public TransferAlreadyCancelledException(Object transferId) {
		super("Fund transfer is already cancelled: " + transferId);
	}
}
