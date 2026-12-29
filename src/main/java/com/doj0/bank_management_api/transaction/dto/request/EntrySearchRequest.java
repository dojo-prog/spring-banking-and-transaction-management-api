package com.doj0.bank_management_api.transaction.dto.request;

import java.util.UUID;

import org.springframework.data.domain.Sort;

import com.doj0.bank_management_api.common.dto.request.PaginatedSearch;
import com.doj0.bank_management_api.transaction.enums.EntrySortField;
import com.doj0.bank_management_api.transaction.enums.LedgerEntryType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EntrySearchRequest 
    extends PaginatedSearch {

    private String keyword; 

    private UUID transactionId;

    private UUID accountId; 

    private LedgerEntryType type; 

    private Integer minAmount; 

    private Integer maxAmount; 

    private EntrySortField sortBy = EntrySortField.CREATED_AT;

    private Sort.Direction direction = Sort.Direction.DESC;
}
