package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;
import java.math.BigDecimal;

public class UnbalancedLedgerTransactionException extends BusinessRuleException {

	public UnbalancedLedgerTransactionException(Object transactionId, BigDecimal totalDebits, BigDecimal totalCredits) {
		super("Ledger transaction " + transactionId + " is unbalanced: total debits " + totalDebits
				+ " does not equal total credits " + totalCredits + ".");
	}
}
