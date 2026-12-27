package com.doj0.bank_management_api.common.exception.custom.transfer;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class TransferCannotBeApprovedException extends BusinessRuleException {

	public TransferCannotBeApprovedException(Object transferId, String currentStatus) {
		super("Fund transfer " + transferId + " cannot be approved in status " + currentStatus + ".");
	}
}
