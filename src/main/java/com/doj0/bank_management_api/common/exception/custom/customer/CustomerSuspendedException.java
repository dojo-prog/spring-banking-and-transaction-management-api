package com.doj0.bank_management_api.common.exception.custom.customer;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class CustomerSuspendedException extends BusinessRuleException {

	public CustomerSuspendedException(Object customerId) {
		super("Customer is suspended: " + customerId);
	}
}
