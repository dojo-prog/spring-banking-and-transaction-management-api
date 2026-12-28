package com.doj0.bank_management_api.customer.enums;

public enum CustomerSortField {
    CREATED_AT("createdAt"),
    NAME("firstName");

    private String field; 

    CustomerSortField(
        String field
    ) {
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
