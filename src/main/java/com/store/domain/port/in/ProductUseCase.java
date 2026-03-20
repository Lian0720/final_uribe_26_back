package com.store.domain.port.in;

import com.store.domain.model.Product;
import java.util.List;

public interface ProductUseCase {

    Product create(Product product);

    Product findById(Long id);

    List<Product> findAll(String size, String color, String category);

    Product update(Long id, Product product);

    void delete(Long id);
}

