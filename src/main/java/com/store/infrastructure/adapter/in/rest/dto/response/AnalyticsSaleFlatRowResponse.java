package com.store.infrastructure.adapter.in.rest.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AnalyticsSaleFlatRowResponse {

    @JsonProperty("id_venta")
    private Long saleId;

    private LocalDate fecha;

    @JsonProperty("vendedor_id")
    private Long sellerId;

    @JsonProperty("vendedor_nombres")
    private String sellerFirstName;

    @JsonProperty("vendedor_apellidos")
    private String sellerLastName;

    @JsonProperty("vendedor_documento")
    private String sellerDocument;

    @JsonProperty("id_detalle")
    private Long detailId;

    @JsonProperty("id_producto")
    private Long productId;

    private String producto;
    private String talla;

    @JsonProperty("cantidad_unitaria")
    private Integer quantity;

    @JsonProperty("precio_unitario")
    private BigDecimal unitPrice;

    @JsonProperty("total_producto")
    private BigDecimal productTotal;

    @JsonProperty("total_productos_vendidos")
    private Integer totalProductsSold;

    @JsonProperty("total_pagar")
    private BigDecimal totalToPay;
}

