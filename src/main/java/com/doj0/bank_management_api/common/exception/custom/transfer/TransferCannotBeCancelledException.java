package com.doj0.bank_management_api.common.exception.custom.transfer;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class TransferCannotBeCancelledException extends BusinessRuleException {

	public TransferCannotBeCancelledException(Object transferId, String currentStatus) {
		super("Fund transfer " + transferId + " cannot be cancelled in status " + currentStatus + ".");
	}
}
