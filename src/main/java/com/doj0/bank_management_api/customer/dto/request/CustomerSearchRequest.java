package com.doj0.bank_management_api.customer.dto.request;

import org.springframework.data.domain.Sort;

import com.doj0.bank_management_api.common.dto.request.PaginatedSearch;
import com.doj0.bank_management_api.customer.enums.CustomerSortField;
import com.doj0.bank_management_api.customer.enums.CustomerStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerSearchRequest
    extends PaginatedSearch {

    private String keyword; 

    private CustomerStatus status; 

    private CustomerSortField sortBy = CustomerSortField.CREATED_AT;

    private Sort.Direction direction = Sort.Direction.DESC;
}
