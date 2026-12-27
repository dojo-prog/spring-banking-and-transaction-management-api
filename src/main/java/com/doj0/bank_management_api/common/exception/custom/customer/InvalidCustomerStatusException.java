package com.doj0.bank_management_api.common.exception.custom.customer;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidCustomerStatusException extends InvalidRequestException {

	public InvalidCustomerStatusException(String status) {
		super("Unsupported customer status: " + status);
	}
}
