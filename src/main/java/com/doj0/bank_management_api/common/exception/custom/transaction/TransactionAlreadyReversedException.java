package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class TransactionAlreadyReversedException extends BusinessRuleException {

	public TransactionAlreadyReversedException(Object transactionId) {
		super("Ledger transaction has already been reversed: " + transactionId);
	}
}
