package com.doj0.bank_management_api.common.exception.custom.idempotency;

import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;

public class InvalidIdempotencyKeyException extends InvalidRequestException {

	public InvalidIdempotencyKeyException(String message) {
		super(message);
	}
}
