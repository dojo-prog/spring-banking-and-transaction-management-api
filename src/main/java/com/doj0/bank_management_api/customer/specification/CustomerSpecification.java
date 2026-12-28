package com.doj0.bank_management_api.customer.specification;

import java.util.Locale;

import org.springframework.data.jpa.domain.Specification;

import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.customer.enums.CustomerStatus;

public class CustomerSpecification {

    public static Specification<Customer> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) {
                return cb.conjunction();
            }

            String pattern = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";

            return cb.or(
                cb.like(cb.lower(root.get("email")), pattern),
                cb.like(cb.lower(root.get("firstName")), pattern),
                cb.like(cb.lower(root.get("lastName")), pattern)
            );
        };
    }

    public static Specification<Customer> hasStatus(CustomerStatus status) {
        return (root, query, cb) -> {
            if (status == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("status"), status);
        };
    }
}
