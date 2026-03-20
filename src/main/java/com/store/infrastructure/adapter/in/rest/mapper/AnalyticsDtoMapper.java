package com.store.infrastructure.adapter.in.rest.mapper;

import com.store.domain.model.AnalyticsSaleFlatRow;
import com.store.domain.model.SalesSummary;
import com.store.infrastructure.adapter.in.rest.dto.response.AnalyticsSaleFlatRowResponse;
import com.store.infrastructure.adapter.in.rest.dto.response.SalesSummaryResponse;
import org.springframework.stereotype.Component;

@Component
public class AnalyticsDtoMapper {

    public SalesSummaryResponse toResponse(SalesSummary summary) {
        return SalesSummaryResponse.builder()
            .totalSales(summary.getTotalSales())
            .totalItemsSold(summary.getTotalItemsSold())
            .totalRevenue(summary.getTotalRevenue())
            .averageTicket(summary.getAverageTicket())
            .build();
    }

    public AnalyticsSaleFlatRowResponse toFlatRowResponse(AnalyticsSaleFlatRow row) {
        return AnalyticsSaleFlatRowResponse.builder()
            .saleId(row.getSaleId())
            .fecha(row.getDate())
            .sellerId(row.getSellerId())
            .sellerFirstName(row.getSellerFirstName())
            .sellerLastName(row.getSellerLastName())
            .sellerDocument(row.getSellerDocument())
            .detailId(row.getDetailId())
            .productId(row.getProductId())
            .producto(row.getProductName())
            .talla(row.getSize())
            .quantity(row.getQuantity())
            .unitPrice(row.getUnitPrice())
            .productTotal(row.getProductTotal())
            .totalProductsSold(row.getTotalProductsSold())
            .totalToPay(row.getTotalToPay())
            .build();
    }
}

