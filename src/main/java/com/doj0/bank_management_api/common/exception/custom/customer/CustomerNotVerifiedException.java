package com.doj0.bank_management_api.common.exception.custom.customer;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class CustomerNotVerifiedException extends BusinessRuleException {

	public CustomerNotVerifiedException(Object customerId) {
		super("Customer is not verified: " + customerId);
	}
}
