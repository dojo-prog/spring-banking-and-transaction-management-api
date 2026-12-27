package com.doj0.bank_management_api.common.exception.custom.customer;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class CustomerNotFoundException extends ResourceNotFoundException {

	public CustomerNotFoundException(Object identifier) {
		super("Customer", identifier);
	}
}
