package com.doj0.bank_management_api.common.exception.custom.transfer;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class TransferCannotBeRejectedException extends BusinessRuleException {

	public TransferCannotBeRejectedException(Object transferId, String currentStatus) {
		super("Fund transfer " + transferId + " cannot be rejected in status " + currentStatus + ".");
	}
}
