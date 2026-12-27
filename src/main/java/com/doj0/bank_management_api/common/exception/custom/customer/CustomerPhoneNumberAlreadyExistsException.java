package com.doj0.bank_management_api.common.exception.custom.customer;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class CustomerPhoneNumberAlreadyExistsException extends ConflictException {

	public CustomerPhoneNumberAlreadyExistsException(String phoneNumber) {
		super("Customer phone number already exists: " + phoneNumber);
	}
}
