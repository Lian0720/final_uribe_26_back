package com.store.infrastructure.adapter.out.persistence.repository;

import com.store.infrastructure.adapter.out.persistence.entity.SaleEntity;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleJpaRepository extends JpaRepository<SaleEntity, Long> {

    List<SaleEntity> findBySellerId(Long sellerId);

    List<SaleEntity> findByDateBetween(LocalDate start, LocalDate end);
}

