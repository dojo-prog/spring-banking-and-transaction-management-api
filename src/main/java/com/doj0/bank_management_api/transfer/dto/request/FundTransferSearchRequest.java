package com.doj0.bank_management_api.transfer.dto.request;

import java.util.UUID;

import org.springframework.data.domain.Sort;

import com.doj0.bank_management_api.common.dto.request.PaginatedSearch;
import com.doj0.bank_management_api.transfer.enums.FundTransferSortField;
import com.doj0.bank_management_api.transfer.enums.FundTransferStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FundTransferSearchRequest
    extends PaginatedSearch {

    private String keyword;

    private UUID ledgerTransactionId;

    private UUID senderAccountId;

    private UUID recipientAccountId;

    private FundTransferStatus status;

    private Integer minAmount;

    private Integer maxAmount;

    private FundTransferSortField sortBy = FundTransferSortField.CREATED_AT;

    private Sort.Direction direction = Sort.Direction.DESC;
}
