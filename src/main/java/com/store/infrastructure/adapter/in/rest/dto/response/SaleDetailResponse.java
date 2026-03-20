package com.store.infrastructure.adapter.in.rest.dto.response;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SaleDetailResponse {

    private Long id;
    private Long productId;
    private String productName;
    private String productSize;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal subtotal;
}

