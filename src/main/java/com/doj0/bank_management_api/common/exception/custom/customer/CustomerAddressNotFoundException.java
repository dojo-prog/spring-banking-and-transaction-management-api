package com.doj0.bank_management_api.common.exception.custom.customer;

import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;

public class CustomerAddressNotFoundException extends ResourceNotFoundException {

	public CustomerAddressNotFoundException(Object identifier) {
		super("Customer address", identifier);
	}
}
