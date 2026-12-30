package com.doj0.bank_management_api.common.exception.custom.idempotency;

import com.doj0.bank_management_api.common.exception.custom.ConflictException;

public class IdempotencyKeyConflictException extends ConflictException {

	public IdempotencyKeyConflictException() {
		super("Idempotency key was already used with a different request payload.");
	}
}
