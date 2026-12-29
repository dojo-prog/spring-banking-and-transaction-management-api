package com.doj0.bank_management_api.fraud.dto.request;

import java.util.UUID;

import org.springframework.data.domain.Sort;

import com.doj0.bank_management_api.common.dto.request.PaginatedSearch;
import com.doj0.bank_management_api.fraud.enums.FraudAlertSortField;
import com.doj0.bank_management_api.fraud.enums.FraudAlertStatus;
import com.doj0.bank_management_api.fraud.enums.FraudRiskLevel;
import com.doj0.bank_management_api.fraud.enums.FraudRuleType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FraudAlertSearchRequest
    extends PaginatedSearch {

    private String keyword;

    private UUID accountId;

    private UUID transactionId;

    private UUID fraudRuleId;

    private FraudRuleType ruleType;

    private FraudRiskLevel riskLevel;

    private FraudAlertStatus status;

    private FraudAlertSortField sortBy = FraudAlertSortField.CREATED_AT;

    private Sort.Direction direction = Sort.Direction.DESC;
}
