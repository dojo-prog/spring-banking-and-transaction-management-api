package com.doj0.bank_management_api.common.exception.custom.customer;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class CustomerClosedException extends BusinessRuleException {

	public CustomerClosedException(Object customerId) {
		super("Customer is closed: " + customerId);
	}
}
