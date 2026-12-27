package com.doj0.bank_management_api.common.exception.custom.report;

import com.doj0.bank_management_api.common.exception.custom.OperationFailedException;

public class ReportGenerationException extends OperationFailedException {

	public ReportGenerationException(String reportType, Throwable cause) {
		super("Failed to generate " + reportType + " report.", cause);
	}
}
