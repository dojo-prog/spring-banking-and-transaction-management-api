package com.doj0.bank_management_api.transaction.enums;

public enum TransactionSortField {
    CREATED_AT("createdAt"),
    POSTED_AT("postedAt");

    private String field;

    TransactionSortField(
        String field
    ) {
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
