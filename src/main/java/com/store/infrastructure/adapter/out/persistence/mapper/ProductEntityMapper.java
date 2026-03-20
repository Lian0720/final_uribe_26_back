package com.store.infrastructure.adapter.out.persistence.mapper;

import com.store.domain.model.Product;
import com.store.infrastructure.adapter.out.persistence.entity.ProductEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductEntityMapper {

    public Product toDomain(ProductEntity entity) {
        return new Product(
            entity.getId(),
            entity.getName(),
            entity.getSize(),
            entity.getColor(),
            entity.getCategory(),
            entity.getUnitPrice(),
            entity.getStock()
        );
    }

    public ProductEntity toEntity(Product product) {
        return new ProductEntity(
            product.getId(),
            product.getName(),
            product.getSize(),
            product.getColor(),
            product.getCategory(),
            product.getUnitPrice(),
            product.getStock()
        );
    }
}

