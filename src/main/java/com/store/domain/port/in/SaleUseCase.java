package com.store.domain.port.in;

import com.store.domain.model.Sale;
import java.util.List;

public interface SaleUseCase {

    Sale create(Sale sale);

    Sale findById(Long id);

    List<Sale> findAll();

    List<Sale> findBySellerId(Long sellerId);
}

