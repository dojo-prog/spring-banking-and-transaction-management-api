package com.doj0.bank_management_api.common.exception.custom.statement;

import com.doj0.bank_management_api.common.exception.custom.OperationFailedException;

public class StatementDownloadException extends OperationFailedException {

	public StatementDownloadException(Object statementId, Throwable cause) {
		super("Failed to download statement " + statementId + ".", cause);
	}
}
