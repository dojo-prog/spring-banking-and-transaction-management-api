package com.doj0.bank_management_api.common.exception.custom.account;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;
import java.math.BigDecimal;

public class AccountClosureNotAllowedException extends BusinessRuleException {

	public AccountClosureNotAllowedException(Object accountId, BigDecimal currentBalance) {
		super("Bank account " + accountId + " cannot be closed because its balance is not zero: "
				+ currentBalance + ".");
	}
}
