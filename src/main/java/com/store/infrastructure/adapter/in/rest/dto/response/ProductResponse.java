package com.store.infrastructure.adapter.in.rest.dto.response;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProductResponse {

    private Long id;
    private String name;
    private String size;
    private String color;
    private String category;
    private BigDecimal unitPrice;
    private Integer stock;
}

