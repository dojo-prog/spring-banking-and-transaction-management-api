package com.doj0.bank_management_api.transaction.dto.request;

import org.springframework.data.domain.Sort;

import com.doj0.bank_management_api.common.dto.request.PaginatedSearch;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionStatus;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionType;
import com.doj0.bank_management_api.transaction.enums.TransactionSortField;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransactionSearchRequest
    extends PaginatedSearch {

    private String keyword;

    private LedgerTransactionType type;

    private LedgerTransactionStatus status; 

    private TransactionSortField sortBy = TransactionSortField.CREATED_AT;

    private Sort.Direction direction = Sort.Direction.DESC;
}
