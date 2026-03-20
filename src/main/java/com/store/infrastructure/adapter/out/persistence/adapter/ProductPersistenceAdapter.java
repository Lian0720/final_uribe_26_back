package com.store.infrastructure.adapter.out.persistence.adapter;

import com.store.domain.model.Product;
import com.store.domain.port.out.ProductRepositoryPort;
import com.store.infrastructure.adapter.out.persistence.mapper.ProductEntityMapper;
import com.store.infrastructure.adapter.out.persistence.repository.ProductJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductPersistenceAdapter implements ProductRepositoryPort {

    private final ProductJpaRepository productJpaRepository;
    private final ProductEntityMapper mapper;

    @Override
    public Product save(Product product) {
        return mapper.toDomain(productJpaRepository.save(mapper.toEntity(product)));
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return productJpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public void deleteById(Long id) {
        productJpaRepository.deleteById(id);
    }
}

