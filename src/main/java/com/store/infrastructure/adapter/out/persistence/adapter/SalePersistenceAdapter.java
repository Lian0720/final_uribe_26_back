package com.store.infrastructure.adapter.out.persistence.adapter;

import com.store.domain.model.Sale;
import com.store.domain.port.out.SaleRepositoryPort;
import com.store.infrastructure.adapter.out.persistence.mapper.SaleEntityMapper;
import com.store.infrastructure.adapter.out.persistence.repository.SaleJpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SalePersistenceAdapter implements SaleRepositoryPort {

    private final SaleJpaRepository saleJpaRepository;
    private final SaleEntityMapper mapper;

    @Override
    public Sale save(Sale sale) {
        return mapper.toDomain(saleJpaRepository.save(mapper.toEntity(sale)));
    }

    @Override
    public Optional<Sale> findById(Long id) {
        return saleJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Sale> findAll() {
        return saleJpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Sale> findBySellerId(Long sellerId) {
        return saleJpaRepository.findBySellerId(sellerId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Sale> findByDateBetween(LocalDate start, LocalDate end) {
        return saleJpaRepository.findByDateBetween(start, end).stream().map(mapper::toDomain).toList();
    }
}

