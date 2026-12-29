package com.doj0.bank_management_api.limit.dto.request;

import java.util.UUID;

import org.springframework.data.domain.Sort;

import com.doj0.bank_management_api.common.dto.request.PaginatedSearch;
import com.doj0.bank_management_api.limit.enums.TransactionLimitPeriod;
import com.doj0.bank_management_api.limit.enums.TransactionLimitSortField;
import com.doj0.bank_management_api.limit.enums.TransactionLimitType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransactionLimitSearchRequest
    extends PaginatedSearch {

    private String keyword;

    private UUID accountId;

    private TransactionLimitType type;

    private TransactionLimitPeriod period;

    private Boolean enabled;

    private Integer minAmount;

    private Integer maxAmount;

    private TransactionLimitSortField sortBy =
        TransactionLimitSortField.CREATED_AT;

    private Sort.Direction direction = Sort.Direction.DESC;
}
