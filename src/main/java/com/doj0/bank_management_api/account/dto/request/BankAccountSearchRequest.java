package com.doj0.bank_management_api.account.dto.request;

import java.util.UUID;

import org.springframework.data.domain.Sort;

import com.doj0.bank_management_api.account.enums.BankAccountSortField;
import com.doj0.bank_management_api.account.enums.BankAccountStatus;
import com.doj0.bank_management_api.common.dto.request.PaginatedSearch;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BankAccountSearchRequest
    extends PaginatedSearch {

    private String keyword;

    private UUID customerId;

    private BankAccountStatus status;

    private Integer minBalance;

    private Integer maxBalance;

    private BankAccountSortField sortBy = BankAccountSortField.CREATED_AT;

    private Sort.Direction direction = Sort.Direction.DESC;
}
