package com.store.infrastructure.adapter.in.rest.dto.response;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SalesSummaryResponse {

    private Long totalSales;
    private Integer totalItemsSold;
    private BigDecimal totalRevenue;
    private BigDecimal averageTicket;
}

