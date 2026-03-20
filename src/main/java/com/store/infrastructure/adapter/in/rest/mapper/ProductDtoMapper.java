package com.store.infrastructure.adapter.in.rest.mapper;

import com.store.domain.model.Product;
import com.store.infrastructure.adapter.in.rest.dto.request.CreateProductRequest;
import com.store.infrastructure.adapter.in.rest.dto.response.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductDtoMapper {

    public Product toDomain(CreateProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setSize(request.getSize());
        product.setColor(request.getColor());
        product.setCategory(request.getCategory());
        product.setUnitPrice(request.getUnitPrice());
        product.setStock(request.getStock());
        return product;
    }

    public ProductResponse toResponse(Product product) {
        return ProductResponse.builder()
            .id(product.getId())
            .name(product.getName())
            .size(product.getSize())
            .color(product.getColor())
            .category(product.getCategory())
            .unitPrice(product.getUnitPrice())
            .stock(product.getStock())
            .build();
    }
}

