package com.doj0.bank_management_api.common.exception.custom.transaction;

import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;

public class TransactionNotReversibleException extends BusinessRuleException {

	public TransactionNotReversibleException(Object transactionId, String currentStatus) {
		super("Ledger transaction " + transactionId + " cannot be reversed in status " + currentStatus + ".");
	}
}
