package com.doj0.bank_management_api.common.exception.custom.transfer;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class TransferOnHoldException extends BusinessRuleException {

	public TransferOnHoldException(Object transferId) {
		super("Fund transfer is on hold: " + transferId);
	}
}
