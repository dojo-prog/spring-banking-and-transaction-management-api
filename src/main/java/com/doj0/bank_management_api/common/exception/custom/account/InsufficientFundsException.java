package com.doj0.bank_management_api.common.exception.custom.account;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;
import java.math.BigDecimal;

public class InsufficientFundsException extends BusinessRuleException {

	public InsufficientFundsException(Object accountId, BigDecimal availableBalance, BigDecimal requiredAmount) {
		super("Insufficient funds in account " + accountId + ": available " + availableBalance
				+ ", required " + requiredAmount + ".");
	}
}
