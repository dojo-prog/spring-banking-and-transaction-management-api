package com.doj0.bank_management_api.security.user.dto.request;

import org.springframework.data.domain.Sort;

import com.doj0.bank_management_api.common.dto.request.PaginatedSearch;
import com.doj0.bank_management_api.security.user.enums.UserSortField;
import com.doj0.bank_management_api.security.user.enums.UserStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSearchRequest
    extends PaginatedSearch {

    private String keyword; 

    private UserStatus status; 

    private UserSortField sortBy = UserSortField.CREATED_AT; 

    private Sort.Direction direction = Sort.Direction.DESC;
}
