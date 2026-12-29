package com.doj0.bank_management_api.transaction.enums;

public enum EntrySortField {
    CREATED_AT("createdAt"),
    AMOUNT("amount");

    private String field;

    EntrySortField(
        String field
    ) {
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
