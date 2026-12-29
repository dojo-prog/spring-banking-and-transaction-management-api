package com.doj0.bank_management_api.fraud.enums;

public enum FraudAlertSortField {
    CREATED_AT("createdAt"),
    REVIEWED_AT("reviewedAt");

    private String field;

    FraudAlertSortField(
        String field
    ) {
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
