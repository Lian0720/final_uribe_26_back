package com.store.infrastructure.adapter.in.rest.mapper;

import com.store.domain.model.Employee;
import com.store.domain.model.Product;
import com.store.domain.model.Sale;
import com.store.domain.model.SaleDetail;
import com.store.infrastructure.adapter.in.rest.dto.request.CreateSaleRequest;
import com.store.infrastructure.adapter.in.rest.dto.request.SaleDetailRequest;
import com.store.infrastructure.adapter.in.rest.dto.response.SaleDetailResponse;
import com.store.infrastructure.adapter.in.rest.dto.response.SaleResponse;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class SaleDtoMapper {

    private final EmployeeDtoMapper employeeDtoMapper;

    public SaleDtoMapper(EmployeeDtoMapper employeeDtoMapper) {
        this.employeeDtoMapper = employeeDtoMapper;
    }

    public Sale toDomain(CreateSaleRequest request) {
        Sale sale = new Sale();
        Employee seller = new Employee();
        seller.setId(request.getSellerId());
        sale.setSeller(seller);
        sale.setDate(request.getDate());
        sale.setDetails(request.getDetails().stream().map(this::toDetailDomain).toList());
        return sale;
    }

    public SaleResponse toResponse(Sale sale) {
        List<SaleDetailResponse> details = sale.getDetails().stream()
            .map(detail -> SaleDetailResponse.builder()
                .id(detail.getId())
                .productId(detail.getProduct().getId())
                .productName(detail.getProductName())
                .productSize(detail.getProductSize())
                .quantity(detail.getQuantity())
                .unitPrice(detail.getUnitPrice())
                .subtotal(detail.getSubtotal())
                .build())
            .toList();

        return SaleResponse.builder()
            .id(sale.getId())
            .date(sale.getDate())
            .seller(employeeDtoMapper.toResponse(sale.getSeller()))
            .details(details)
            .totalItems(sale.getTotalItems())
            .total(sale.getTotal())
            .build();
    }

    private SaleDetail toDetailDomain(SaleDetailRequest request) {
        SaleDetail detail = new SaleDetail();
        Product product = new Product();
        product.setId(request.getProductId());
        detail.setProduct(product);
        detail.setQuantity(request.getQuantity());
        return detail;
    }
}

