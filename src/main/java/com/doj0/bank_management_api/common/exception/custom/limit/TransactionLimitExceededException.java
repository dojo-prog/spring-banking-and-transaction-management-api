package com.doj0.bank_management_api.common.exception.custom.limit;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;
import java.math.BigDecimal;

public class TransactionLimitExceededException extends BusinessRuleException {

	public TransactionLimitExceededException(Object accountId, String type, String period) {
		super("Transaction limit exceeded for account " + accountId + " (type: " + type
				+ ", period: " + period + ").");
	}

	public TransactionLimitExceededException(Object accountId, String type, String period,
			BigDecimal limitAmount, BigDecimal attemptedAmount) {
		super("Transaction limit exceeded for account " + accountId + " (type: " + type
				+ ", period: " + period + "): limit " + limitAmount + ", attempted " + attemptedAmount + ".");
	}
}
