package com.doj0.bank_management_api.common.exception.custom.customer;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class CustomerInUseException extends ConflictException {

	public CustomerInUseException(Object customerId) {
		super("Customer is referenced by existing records and cannot be deleted: " + customerId);
	}
}
