package com.doj0.bank_management_api.common.exception.custom.transfer;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class FundTransferNotFoundException extends ResourceNotFoundException {

	public FundTransferNotFoundException(Object identifier) {
		super("Fund transfer", identifier);
	}
}
