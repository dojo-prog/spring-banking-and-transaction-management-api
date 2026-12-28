package com.doj0.bank_management_api.common.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaginatedSearch {

    private Integer page = 0; 

    private Integer size = 10;
}
