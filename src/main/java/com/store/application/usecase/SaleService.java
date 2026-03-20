package com.store.application.usecase;

import com.store.domain.exception.BusinessException;
import com.store.domain.exception.InsufficientStockException;
import com.store.domain.exception.InvalidRoleException;
import com.store.domain.exception.ResourceNotFoundException;
import com.store.domain.model.Employee;
import com.store.domain.model.EmployeeRole;
import com.store.domain.model.Product;
import com.store.domain.model.Sale;
import com.store.domain.model.SaleDetail;
import com.store.domain.port.in.SaleUseCase;
import com.store.domain.port.out.EmployeeRepositoryPort;
import com.store.domain.port.out.ProductRepositoryPort;
import com.store.domain.port.out.SaleRepositoryPort;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SaleService implements SaleUseCase {

    private final SaleRepositoryPort saleRepository;
    private final EmployeeRepositoryPort employeeRepository;
    private final ProductRepositoryPort productRepository;

    @Override
    @Transactional
    public Sale create(Sale sale) {
        if (sale.getDetails() == null || sale.getDetails().isEmpty()) {
            throw new BusinessException("EMPTY_SALE", "La venta debe tener al menos un producto");
        }

        Employee seller = employeeRepository.findById(sale.getSeller().getId())
            .orElseThrow(() -> new ResourceNotFoundException("Vendedor", sale.getSeller().getId()));

        if (seller.getRole() == EmployeeRole.CLIENT) {
            throw new InvalidRoleException("El empleado no tiene permisos para registrar ventas");
        }

        BigDecimal total = BigDecimal.ZERO;
        int totalItems = 0;

        for (SaleDetail detail : sale.getDetails()) {
            Product product = productRepository.findById(detail.getProduct().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Producto", detail.getProduct().getId()));

            if (product.getStock() < detail.getQuantity()) {
                throw new InsufficientStockException(product.getName(), detail.getQuantity(), product.getStock());
            }

            product.setStock(product.getStock() - detail.getQuantity());
            productRepository.save(product);

            BigDecimal subtotal = product.getUnitPrice().multiply(BigDecimal.valueOf(detail.getQuantity()));
            detail.setProduct(product);
            detail.setProductName(product.getName());
            detail.setProductSize(product.getSize());
            detail.setUnitPrice(product.getUnitPrice());
            detail.setSubtotal(subtotal);

            total = total.add(subtotal);
            totalItems += detail.getQuantity();
        }

        sale.setSeller(seller);
        sale.setDate(sale.getDate() == null ? LocalDate.now() : sale.getDate());
        sale.setTotalItems(totalItems);
        sale.setTotal(total);
        return saleRepository.save(sale);
    }

    @Override
    public Sale findById(Long id) {
        return saleRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Venta", id));
    }

    @Override
    public List<Sale> findAll() {
        return saleRepository.findAll();
    }

    @Override
    public List<Sale> findBySellerId(Long sellerId) {
        return saleRepository.findBySellerId(sellerId);
    }
}

