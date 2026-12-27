package com.doj0.bank_management_api.common.exception.custom.customer;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class CustomerNumberAlreadyExistsException extends ConflictException {

	public CustomerNumberAlreadyExistsException(String customerNumber) {
		super("Customer number already exists: " + customerNumber);
	}
}
