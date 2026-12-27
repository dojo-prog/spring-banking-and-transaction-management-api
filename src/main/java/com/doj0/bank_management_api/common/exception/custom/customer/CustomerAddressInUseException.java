package com.doj0.bank_management_api.common.exception.custom.customer;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class CustomerAddressInUseException extends ConflictException {

	public CustomerAddressInUseException(Object addressId) {
		super("Customer address is still referenced by a customer and cannot be deleted: " + addressId);
	}
}
