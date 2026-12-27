package com.doj0.bank_management_api.common.exception.custom.transfer;

import com.doj0.bank_management_api.common.exception.custom.OperationFailedException;

public class FundTransferFailedException extends OperationFailedException {

	public FundTransferFailedException(Object transferId, String reason) {
		super("Fund transfer " + transferId + " failed: " + reason);
	}

	public FundTransferFailedException(Object transferId, String reason, Throwable cause) {
		super("Fund transfer " + transferId + " failed: " + reason, cause);
	}
}
