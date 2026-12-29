package com.doj0.bank_management_api.transfer.enums;

public enum FundTransferSortField {
    CREATED_AT("createdAt"),
    COMPLETED_AT("completedAt"),
    AMOUNT("amount");

    private String field;

    FundTransferSortField(
        String field
    ) {
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
