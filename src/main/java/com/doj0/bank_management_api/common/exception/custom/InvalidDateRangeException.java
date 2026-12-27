package com.doj0.bank_management_api.common.exception.custom;

public class InvalidDateRangeException extends InvalidRequestException {

	public InvalidDateRangeException(Object start, Object end) {
		super("Invalid date range: start date " + start + " must be before end date " + end + ".");
	}

	public InvalidDateRangeException(String message) {
		super(message);
	}
}
