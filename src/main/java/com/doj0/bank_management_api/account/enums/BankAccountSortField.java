package com.doj0.bank_management_api.account.enums;

public enum BankAccountSortField {
    CREATED_AT("createdAt"),
    UPDATED_AT("updatedAt"),
    BALANCE("balance");

    private String field;

    BankAccountSortField(
        String field
    ) {
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
