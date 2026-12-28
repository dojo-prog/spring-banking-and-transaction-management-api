package com.doj0.bank_management_api.security.user.enums;

public enum UserSortField {
    CREATED_AT("createdAt"),
    UPDATED_AT("updatedAt"),
    USERNAME("username"),
    EMAIL("email");

    private String field;

    UserSortField(
        String field
    ) {
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
