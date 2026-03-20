package com.store.infrastructure.adapter.in.rest.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SaleResponse {

    private Long id;
    private LocalDate date;
    private EmployeeResponse seller;
    private List<SaleDetailResponse> details;
    private Integer totalItems;
    private BigDecimal total;
}

