package com.doj0.bank_management_api.common.exception.custom.statement;

import com.doj0.bank_management_api.common.exception.custom.OperationFailedException;

public class StatementGenerationException extends OperationFailedException {

	public StatementGenerationException(Object accountId, Throwable cause) {
		super("Failed to generate statement for account " + accountId + ".", cause);
	}
}
