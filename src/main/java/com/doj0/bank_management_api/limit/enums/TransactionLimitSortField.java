package com.doj0.bank_management_api.limit.enums;

public enum TransactionLimitSortField {
    CREATED_AT("createdAt"),
    UPDATED_AT("updatedAt"),
    LIMIT_AMOUNT("limitAmount");

    private String field;

    TransactionLimitSortField(
        String field
    ) {
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
