package com.store.domain.port.out;

import com.store.domain.model.Sale;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SaleRepositoryPort {

    Sale save(Sale sale);

    Optional<Sale> findById(Long id);

    List<Sale> findAll();

    List<Sale> findBySellerId(Long sellerId);

    List<Sale> findByDateBetween(LocalDate start, LocalDate end);
}

