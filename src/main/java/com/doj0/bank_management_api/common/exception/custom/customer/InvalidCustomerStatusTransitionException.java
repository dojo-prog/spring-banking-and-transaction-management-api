package com.doj0.bank_management_api.common.exception.custom.customer;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class InvalidCustomerStatusTransitionException extends BusinessRuleException {

	public InvalidCustomerStatusTransitionException(String currentStatus, String targetStatus) {
		super("Cannot transition customer status from " + currentStatus + " to " + targetStatus + ".");
	}
}
