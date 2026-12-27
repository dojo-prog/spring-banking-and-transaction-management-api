package com.doj0.bank_management_api.common.exception.custom.customer;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class CustomerEmailAlreadyExistsException extends ConflictException {

	public CustomerEmailAlreadyExistsException(String email) {
		super("Customer email already exists: " + email);
	}
}
