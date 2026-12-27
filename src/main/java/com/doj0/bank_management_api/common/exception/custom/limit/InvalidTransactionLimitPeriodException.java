package com.doj0.bank_management_api.common.exception.custom.limit;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidTransactionLimitPeriodException extends InvalidRequestException {

	public InvalidTransactionLimitPeriodException(String period) {
		super("Unsupported transaction limit period: " + period);
	}
}
