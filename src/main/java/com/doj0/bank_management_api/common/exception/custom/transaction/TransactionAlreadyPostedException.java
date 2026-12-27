package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class TransactionAlreadyPostedException extends BusinessRuleException {

	public TransactionAlreadyPostedException(Object transactionId) {
		super("Ledger transaction is already posted: " + transactionId);
	}
}
