package com.store.application.usecase;

import com.store.domain.exception.ResourceNotFoundException;
import com.store.domain.model.Product;
import com.store.domain.port.in.ProductUseCase;
import com.store.domain.port.out.ProductRepositoryPort;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService implements ProductUseCase {

    private final ProductRepositoryPort productRepository;

    @Override
    public Product create(Product product) {
        normalize(product);
        return productRepository.save(product);
    }

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Producto", id));
    }

    @Override
    public List<Product> findAll(String size, String color, String category) {
        return productRepository.findAll().stream()
            .filter(product -> size == null || product.getSize().equalsIgnoreCase(size))
            .filter(product -> color == null || product.getColor().equalsIgnoreCase(color))
            .filter(product -> category == null || product.getCategory().equalsIgnoreCase(category))
            .toList();
    }

    @Override
    public Product update(Long id, Product product) {
        Product current = findById(id);
        normalize(product);

        current.setName(product.getName());
        current.setSize(product.getSize());
        current.setColor(product.getColor());
        current.setCategory(product.getCategory());
        current.setUnitPrice(product.getUnitPrice());
        current.setStock(product.getStock());

        return productRepository.save(current);
    }

    @Override
    public void delete(Long id) {
        findById(id);
        productRepository.deleteById(id);
    }

    private void normalize(Product product) {
        product.setName(product.getName().trim());
        product.setSize(product.getSize().trim());
        product.setColor(product.getColor().trim());
        product.setCategory(product.getCategory().trim());
    }
}

